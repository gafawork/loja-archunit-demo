package com.example.loja.service;

import com.example.loja.domain.Produto;
import com.example.loja.repository.ProdutoRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class ProdutoService {

    // ✔ injeção por construtor
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    // ✔ método de cache público, não final, em classe não final
    @Cacheable("produtos")
    public Produto buscarPorId(Long id) {
        return repository.buscar(id).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + id));
    }

    public Collection<Produto> listar() {
        return repository.todos();
    }

    // ✘ VIOLAÇÃO CacheableMethodsNotCalledFromSameClass: chamada interna ignora o cache
    public List<Produto> buscarVarios(List<Long> ids) {
        List<Produto> produtos = new ArrayList<>();
        for (Long id : ids) {
            produtos.add(buscarPorId(id));
        }
        return produtos;
    }
}
