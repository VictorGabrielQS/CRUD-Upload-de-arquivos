package com.VictorCode.CRUD_Upload_de_arquivos.controllers;


import com.VictorCode.CRUD_Upload_de_arquivos.business.ProdutoService;
import com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Entitys.Produto;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;


    @PostMapping
    public ResponseEntity<Produto> criarProduto(
            @RequestParam String nome,
            @RequestParam long preco,
            @RequestParam int quantidade,
            @RequestParam(required = false) MultipartFile imagem
    )throws IOException {

        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setQuantidade(quantidade);
        if (imagem != null){ produto.setImagem(imagem.getBytes()); }

        return ResponseEntity.ok(produtoService.criarProduto(produto));
    }


    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodosProdutos(){
        return ResponseEntity.ok(
                produtoService.retornarTodosProdutos()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Integer id){
        return produtoService.retornarProdutoPorId(id)
                        .map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build()); // Retorna 404 se não for encontrado
    }



}
