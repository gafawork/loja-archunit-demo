package com.example.loja.repository;

import com.example.loja.domain.Produto;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// ✔ Exemplo correto: repository sem dependências de outras camadas
@Repository
public class ProdutoRepository {

    private final Map<Long, Produto> produtos = new ConcurrentHashMap<>(Map.of(
            1L, new Produto(1L, "Teclado", new BigDecimal("199.90")),
            2L, new Produto(2L, "Mouse", new BigDecimal("89.90"))));

    public Optional<Produto> buscar(Long id) {
        return Optional.ofNullable(produtos.get(id));
    }

    public Collection<Produto> todos() {
        return produtos.values();
    }
}
