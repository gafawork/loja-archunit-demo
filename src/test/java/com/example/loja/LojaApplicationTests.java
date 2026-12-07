package com.example.loja;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Mostra que a aplicação sobe normalmente apesar das violações: esses problemas não dão erro de
 * compilação nem de inicialização; eles simplesmente fazem o Spring ignorar @Async, @Scheduled,
 * cache, transações etc. em tempo de execução. Por isso a validação com ArchUnit é útil.
 */
@SpringBootTest
class LojaApplicationTests {

    @Test
    void contextLoads() {
    }
}
