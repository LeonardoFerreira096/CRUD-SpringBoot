package com.example.crud_produtos.service;

import com.example.crud_produtos.exception.ProdutoNotFoundException;
import com.example.crud_produtos.model.Produto;
import com.example.crud_produtos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produto> listarTodosProdutos() {
        return produtoRepository.findAll();
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto buscarProdutoPorId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new ProdutoNotFoundException(id));
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto atualizarProduto(Long id, Produto produtoNovo) {
        Produto produtoExistente = buscarProdutoPorId(id);
        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setDescricao(produtoNovo.getDescricao());
        produtoExistente.setPreco(produtoNovo.getPreco());
        return produtoRepository.save(produtoExistente);
    }

}
