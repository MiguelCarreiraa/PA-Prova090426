package com.Carreira.PA_Prova090426.services;

import com.Carreira.PA_Prova090426.models.ProdutoModel;
import com.Carreira.PA_Prova090426.repositories.ProdutoRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

        @Autowired
        ProdutoRepository produtoRepository;

        public ProdutoModel criarProduto(ProdutoModel produtoModel) {
            return produtoRepository.save(produtoModel);
        }

        public List<ProdutoModel> findAllProdutos() {
            return produtoRepository.findAll();
        }

        public Optional<ProdutoModel> buscarProdutoPorId(Long id) {
            return produtoRepository.findById(id);
        }

        public ProdutoModel atualizarProduto(ProdutoModel produtoModel, Long id) {
            ProdutoModel produtoAtualizar = produtoRepository.findById(id).get();
            produtoAtualizar.setNome(produtoModel.getNome());
            produtoAtualizar.setPreco(produtoModel.getPreco());
            produtoAtualizar.setDescricao(produtoModel.getDescricao());
            produtoAtualizar.setProdutoStatus(produtoModel.getProdutoStatus());
            return produtoRepository.save(produtoAtualizar);
        }

        public void excluirProduto(Long id) {
            produtoRepository.deleteById(id);
        }


}
