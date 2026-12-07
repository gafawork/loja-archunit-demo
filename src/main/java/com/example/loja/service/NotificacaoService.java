package com.example.loja.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class NotificacaoService {

    // ✘ VIOLAÇÃO AsyncMethodsHaveSuitableReturnType: retorno String se perde na execução assíncrona
    @Async
    public String enviarEmail(String destinatario, String mensagem) {
        return "enviado para " + destinatario;
    }

    // ✔ retorno CompletableFuture é adequado
    @Async
    public CompletableFuture<Boolean> enviarPush(String destinatario) {
        return CompletableFuture.completedFuture(true);
    }

    @Async
    public void enviarSms(String destinatario, String mensagem) {
        // ...
    }

    // ✘ VIOLAÇÃO AsyncMethodsAreProxyable: método final não é interceptado
    @Async
    public final void enviarWhatsapp(String destinatario) {
        // ...
    }

    // ✘ VIOLAÇÃO AsyncMethodsNotCalledFromSameClass: roda de forma síncrona
    public void notificarTudo(String destinatario) {
        enviarSms(destinatario, "Olá");
    }
}
