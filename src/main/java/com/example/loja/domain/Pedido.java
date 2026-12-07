package com.example.loja.domain;

import java.util.List;

public record Pedido(Long id, String clienteEmail, List<Long> produtoIds) {
}
