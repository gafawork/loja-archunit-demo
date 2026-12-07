package com.example.loja.job;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RelatorioJob {

    // ✘ VIOLAÇÃO ScheduledMethodsHaveNoParameters
    // ✘ VIOLAÇÃO EnableSchedulingIsPresentIfScheduledMethodsExist (nunca executa: falta @EnableScheduling)
    @Scheduled(cron = "0 0 6 * * *")
    public void gerarRelatorioDiario(String formato) {
        // ...
    }
}
