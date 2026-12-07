package com.example.loja.repository;

import com.example.loja.domain.Pedido;
import com.example.loja.service.NotificacaoService;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PedidoRepository {

    private final Map<Long, Pedido> pedidos = new ConcurrentHashMap<>();

    // ✘ VIOLAÇÃO DependenciesOfRepositories: repository dependendo de um service
    private final NotificacaoService notificacaoService;

    public PedidoRepository(NotificacaoService notificacaoService) {
        this.notificacaoService = notificacaoService;
    }

    public Pedido salvar(Pedido pedido) {
        pedidos.put(pedido.id(), pedido);
        notificacaoService.enviarSms(pedido.clienteEmail(), "Pedido salvo");
        return pedido;
    }

    public List<Pedido> todos() {
        return List.copyOf(pedidos.values());
    }
}
