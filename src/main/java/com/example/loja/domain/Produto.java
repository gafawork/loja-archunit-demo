package com.example.loja.domain;

import java.math.BigDecimal;

public record Produto(Long id, String nome, BigDecimal preco) {
}
