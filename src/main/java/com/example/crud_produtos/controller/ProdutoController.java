package com.example.crud_produtos.controller;

import com.example.crud_produtos.model.Produto;
import com.example.crud_produtos.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;


    @GetMapping
    public List<Produto> listarTodos() {
        return produtoService.listarTodosProdutos();
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
       return produtoService.buscarProdutoPorId(id);
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return produtoService.salvarProduto(produto);
    }


    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        return produtoService.atualizarProduto(id,produto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
       produtoService.deletarProduto(id);
    }
}
                                    