package com.example.loja;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.EvaluationResult;
import io.github.springarchunit.rules.SpringAsyncRules;
import io.github.springarchunit.rules.SpringBootRules;
import io.github.springarchunit.rules.SpringCacheRules;
import io.github.springarchunit.rules.SpringComponentRules;
import io.github.springarchunit.rules.SpringControllerRules;
import io.github.springarchunit.rules.SpringInjectionRules;
import io.github.springarchunit.rules.SpringRetryRules;
import io.github.springarchunit.rules.SpringScheduledRules;
import io.github.springarchunit.rules.SpringTransactionalRules;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Prova que a biblioteca funciona: para cada regra, confere se ela acusa (ou não) exatamente o
 * que foi plantado no código da loja, inclusive o trecho que deve aparecer na mensagem.
 * Este teste PASSA.
 */
class ExpectedViolationsTest {

    /** Regra -> trecho que deve aparecer no relatório de violação. */
    private static final Map<String, String> EXPECTED_VIOLATIONS = Map.ofEntries(
            Map.entry("AsyncMethodsAreProxyable", "enviarWhatsapp"),
            Map.entry("AsyncMethodsHaveSuitableReturnType", "enviarEmail"),
            Map.entry("AsyncMethodsNotCalledFromSameClass", "notificarTudo"),
            Map.entry("EnableAsyncIsPresentIfAsyncMethodsExist", "@EnableAsync"),
            Map.entry("CacheableMethodsNotCalledFromSameClass", "buscarVarios"),
            Map.entry("DependenciesOfControllers", "ProdutoController"),
            Map.entry("DependenciesOfRepositories", "NotificacaoService"),
            Map.entry("ControllerNameWithoutRequestMapping", "@RequestMapping(\"/pedidos\")"),
            Map.entry("EnableSchedulingIsPresentIfScheduledMethodsExist", "@EnableScheduling"),
            Map.entry("ScheduledMethodsHaveNoParameters", "gerarRelatorioDiario"),
            Map.entry("TransactionalMethodsAreProxyable", "registrarAuditoria"),
            Map.entry("TransactionalMethodsNotCalledFromSameClass", "salvarHistorico"),
            Map.entry("NoFieldInjection", "pedidoRepository"),
            Map.entry("AllTypesInApplicationPackage", "FormatadorMoeda"));

    private static JavaClasses classes;

    @BeforeAll
    static void importClasses() {
        classes = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("com.example");
    }

    static Stream<Arguments> allRules() throws IllegalAccessException {
        List<Arguments> rules = new ArrayList<>();
        for (Class<?> group : List.of(SpringAsyncRules.class, SpringCacheRules.class, SpringComponentRules.class,
                SpringControllerRules.class, SpringScheduledRules.class, SpringRetryRules.class,
                SpringTransactionalRules.class, SpringInjectionRules.class, SpringBootRules.class)) {
            for (Field field : group.getFields()) {
                if (Modifier.isStatic(field.getModifiers()) && ArchRule.class.isAssignableFrom(field.getType())) {
                    rules.add(Arguments.of(field.getName(), field.get(null)));
                }
            }
        }
        return rules.stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("allRules")
    void ruleReportsExactlyWhatWasPlanted(String ruleName, ArchRule rule) {
        EvaluationResult result = rule.evaluate(classes);
        String report = result.getFailureReport().toString();

        if (EXPECTED_VIOLATIONS.containsKey(ruleName)) {
            assertTrue(result.hasViolation(), ruleName + " deveria acusar violação");
            String expected = EXPECTED_VIOLATIONS.get(ruleName);
            assertTrue(report.contains(expected),
                    () -> ruleName + " deveria mencionar '" + expected + "', mas o relatório foi:\n" + report);
            System.out.println(report); // para ver as mensagens no console
        } else {
            assertFalse(result.hasViolation(), () -> ruleName + " não deveria acusar nada:\n" + report);
        }
    }

    @Test
    void allExpectedRulesExist() throws IllegalAccessException {
        long found = allRules().filter(a -> EXPECTED_VIOLATIONS.containsKey((String) a.get()[0])).count();
        assertEquals(EXPECTED_VIOLATIONS.size(), found, "algum nome em EXPECTED_VIOLATIONS não corresponde a uma regra");
    }
}
