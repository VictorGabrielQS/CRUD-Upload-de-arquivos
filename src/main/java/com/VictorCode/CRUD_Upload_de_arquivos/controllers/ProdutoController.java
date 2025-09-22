package com.VictorCode.CRUD_Upload_de_arquivos.controllers;


import com.VictorCode.CRUD_Upload_de_arquivos.business.ProdutoService;
import com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Entitys.Produto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
@AllArgsConstructor
public class ProdutoController {
    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto){
        return ResponseEntity.ok(
                produtoService.criarProduto(produto));
    }


    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodosProdutos(){
        return ResponseEntity.ok(
                produtoService.retornarTodosProdutos()
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<Optional<Produto>> buscarTodosProdutos(@PathVariable Integer id){
        return ResponseEntity.ok(
                produtoService.retornarProdutoPorId(id)
        );
    }



}
