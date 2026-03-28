package br.com.fiap.produtosms.service;

import br.com.fiap.produtosms.entities.Produto;
import br.com.fiap.produtosms.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoServiceImpl(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Override
    public Produto findById(UUID id) {
        return this.produtoRepository.findById(id).orElseThrow(() -> new NoSuchElementException());
    }

    @Override
    public List<Produto> findAll() {
        return this.produtoRepository.findAll();
    }

    @Override
    public void saveOrUpdate(Produto produto) {
        this.produtoRepository.save(produto);
    }

    @Override
    public boolean existsById(UUID id) {
        return this.produtoRepository.existsById(id);
    }

    @Override
    public void deleteById(UUID id) {
        this.produtoRepository.deleteById(id);
    }
}