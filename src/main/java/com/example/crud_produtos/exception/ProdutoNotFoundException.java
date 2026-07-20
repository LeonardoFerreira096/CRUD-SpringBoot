package com.example.crud_produtos.exception;

public class ProdutoNotFoundException extends RuntimeException{
    public ProdutoNotFoundException (Long id){
        super("Produto com o id: " + id + " não foi encontrado");
    }
}
