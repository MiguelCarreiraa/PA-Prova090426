package com.Carreira.PA_Prova090426.repositories;

import com.Carreira.PA_Prova090426.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

}
