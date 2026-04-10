package com.Carreira.PA_Prova090426.controllers;

import com.Carreira.PA_Prova090426.models.ProdutoModel;
import com.Carreira.PA_Prova090426.repositories.ProdutoRepository;
import com.Carreira.PA_Prova090426.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoModel> save(@RequestBody ProdutoModel produtoModel) {
        return ResponseEntity.status(201).body(produtoService.criarProduto(produtoModel));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> findAll() {
        return ResponseEntity.ok(produtoService.findAllProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoModel> buscarProdutoPorId(@PathVariable Long id) {
        Optional<ProdutoModel> produtoModel = produtoService.buscarProdutoPorId(id);
        if (produtoModel.isPresent()) {
            return ResponseEntity.ok(produtoModel.get());
        }else  {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<ProdutoModel> atualizarProduto(@PathVariable Long id, @RequestBody ProdutoModel produtoModel) {
        Optional<ProdutoModel> produtoModel1 = produtoService.buscarProdutoPorId(id);
        if (produtoModel1.isPresent()) {
            return ResponseEntity.ok(produtoService.atualizarProduto(produtoModel, id));
        }else  {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProdutoPorId(@PathVariable Long id) {
        Optional<ProdutoModel> produtoModel1 = produtoService.buscarProdutoPorId(id);
        if (produtoModel1.isPresent()) {
            produtoService.excluirProduto(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
