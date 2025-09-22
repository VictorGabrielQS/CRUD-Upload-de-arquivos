package com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Repository;

import com.VictorCode.CRUD_Upload_de_arquivos.infrastructure.Entitys.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto , Integer> {
}
