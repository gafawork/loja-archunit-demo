package com.example.loja;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.junit.ArchTests;
import io.github.springarchunit.SpringRules;

/**
 * É assim que um projeto real usa a biblioteca: uma classe, todas as regras.
 * <p>
 * Neste exemplo ESTE TESTE FALHA DE PROPÓSITO: o código da loja tem violações espalhadas
 * (marcadas com "✘ VIOLAÇÃO" nos comentários) para mostrar as mensagens geradas.
 * <p>
 * Analisa "com.example" (e não só "com.example.loja") para enxergar também a classe
 * com.example.utilitarios.FormatadorMoeda, que está fora do pacote da aplicação.
 */
@AnalyzeClasses(packages = "com.example", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    @ArchTest
    static final ArchTests springRules = ArchTests.in(SpringRules.class);
}
