package com.example.loja.web;

import com.example.loja.domain.Pedido;
import com.example.loja.service.PedidoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// ✘ VIOLAÇÃO ControllerNameWithoutRequestMapping: "/pedidos" vira o NOME do bean, não o path
@RestController("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    // ✘ VIOLAÇÃO DependenciesOfControllers: controller dependendo de outro controller
    private final ProdutoController produtoController;

    public PedidoController(PedidoService pedidoService, ProdutoController produtoController) {
        this.pedidoService = pedidoService;
        this.produtoController = produtoController;
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listar();
    }

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        pedido.produtoIds().forEach(produtoController::buscar);
        return pedidoService.criar(pedido);
    }
}
