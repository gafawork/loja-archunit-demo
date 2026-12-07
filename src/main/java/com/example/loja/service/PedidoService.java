package com.example.loja.service;

import com.example.loja.domain.Pedido;
import com.example.loja.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    // ✘ VIOLAÇÃO NoFieldInjection: injeção por campo
    @Autowired
    private PedidoRepository pedidoRepository;

    // ✔ service dependendo de service é permitido
    @Autowired
    private ProdutoService produtoService;

    public Pedido criar(Pedido pedido) {
        produtoService.buscarVarios(pedido.produtoIds()); // valida que os produtos existem
        Pedido salvo = pedidoRepository.salvar(pedido);
        registrarAuditoria(salvo);
        salvarHistorico(salvo); // ✘ VIOLAÇÃO TransactionalMethodsNotCalledFromSameClass
        return salvo;
    }

    public List<Pedido> listar() {
        return pedidoRepository.todos();
    }

    // ✘ VIOLAÇÃO TransactionalMethodsAreProxyable: método privado não é interceptado
    @Transactional
    private void registrarAuditoria(Pedido pedido) {
        // ...
    }

    // Deveria rodar numa transação nova, mas a chamada interna em criar() ignora o REQUIRES_NEW
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void salvarHistorico(Pedido pedido) {
        // ...
    }
}
