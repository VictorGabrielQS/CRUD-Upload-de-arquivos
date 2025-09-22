package com.VictorCode.CRUD_Upload_de_arquivos.business;

import com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Entitys.Produto;
import com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepository;


    // Criar Produto
    public Produto criarProduto(@RequestBody Produto produto){
        return produtoRepository.save(produto);
    }


    // Retornar Todos os Produtos Cadastrados
    public List<Produto> retornarTodosProdutos(){
        return produtoRepository.findAll();
    }


    // Retornar Produto por Id
    public Optional<Produto> retornarProdutoPorId(@PathVariable Integer id){
        return produtoRepository.findById(id);
    }


}
