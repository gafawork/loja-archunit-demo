# loja-archunit-demo

Aplicação Spring Boot de exemplo (uma lojinha com produtos e pedidos) que usa a biblioteca
**spring-boot-archunit-rules**. O código tem **14 violações plantadas de propósito**, cada uma marcada
com `✘ VIOLAÇÃO` nos comentários, ao lado de código correto (`✔`).

## Como rodar

```bash
# 1. Instale a biblioteca no repositório Maven local
cd spring-boot-archunit-rules
mvn clean install

# 2. Rode os testes da loja
cd ../loja-archunit-demo
mvn test
```

### O que esperar

| Teste | Resultado | Para quê |
|---|---|---|
| `ArchitectureTest` | **falha (de propósito)** | Uso real da biblioteca: uma classe, todas as regras. Mostra as mensagens de violação no console. |
| `ExpectedViolationsTest` | passa | Confere regra por regra que cada violação plantada foi detectada e que as regras sem violação ficaram limpas. |
| `LojaApplicationTests` | passa | Mostra que a aplicação sobe normalmente: esses erros não quebram compilação nem inicialização, o Spring só ignora as anotações. |

Para rodar só os testes que passam:

```bash
mvn test -Dtest='ExpectedViolationsTest,LojaApplicationTests'
```

## Violações plantadas

| Regra | Onde |
|---|---|
| `AsyncMethodsAreProxyable` | `NotificacaoService.enviarWhatsapp` é `final` |
| `AsyncMethodsHaveSuitableReturnType` | `NotificacaoService.enviarEmail` retorna `String` |
| `AsyncMethodsNotCalledFromSameClass` | `NotificacaoService.notificarTudo` chama `enviarSms` |
| `EnableAsyncIsPresentIfAsyncMethodsExist` | não há `@EnableAsync` |
| `CacheableMethodsNotCalledFromSameClass` | `ProdutoService.buscarVarios` chama `buscarPorId` |
| `DependenciesOfControllers` | `PedidoController` depende de `ProdutoController` |
| `DependenciesOfRepositories` | `PedidoRepository` depende de `NotificacaoService` |
| `ControllerNameWithoutRequestMapping` | `@RestController("/pedidos")` sem `@RequestMapping` |
| `EnableSchedulingIsPresentIfScheduledMethodsExist` | não há `@EnableScheduling` |
| `ScheduledMethodsHaveNoParameters` | `RelatorioJob.gerarRelatorioDiario(String)` |
| `TransactionalMethodsAreProxyable` | `PedidoService.registrarAuditoria` é `private` |
| `TransactionalMethodsNotCalledFromSameClass` | `PedidoService.criar` chama `salvarHistorico` (`REQUIRES_NEW` ignorado) |
| `NoFieldInjection` | `@Autowired` em campos de `PedidoService` |
| `AllTypesInApplicationPackage` | `com.example.utilitarios.FormatadorMoeda` fora de `com.example.loja` |

Regras que **passam**: `CacheableMethodsAreProxyable`, `EnableCachingIsPresentIfCacheableMethodsExist`
(há `@EnableCaching`), `DependenciesOfServices`, `ApplicationHasOnlyOneSpringBootConfiguration` e as de
retry (não há `@Retryable`).

## Exercício

Corrija uma violação (por exemplo, adicione `@EnableAsync` na `LojaApplication`) e rode `mvn test` de novo:
a mensagem some do `ArchitectureTest`, e o `ExpectedViolationsTest` passa a falhar para aquela regra,
porque a violação esperada não existe mais. Com tudo corrigido, o `ArchitectureTest` fica verde.
