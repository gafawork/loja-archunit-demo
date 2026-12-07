package com.example.loja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

// ✔ @EnableCaching presente (regra EnableCachingIsPresentIfCacheableMethodsExist passa)
// ✘ falta @EnableAsync       -> EnableAsyncIsPresentIfAsyncMethodsExist
// ✘ falta @EnableScheduling  -> EnableSchedulingIsPresentIfScheduledMethodsExist
@SpringBootApplication
@EnableCaching
public class LojaApplication {

    public static void main(String[] args) {
        SpringApplication.run(LojaApplication.class, args);
    }
}
