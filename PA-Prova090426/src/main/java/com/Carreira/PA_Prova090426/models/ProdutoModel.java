package com.Carreira.PA_Prova090426.models;

import com.Carreira.PA_Prova090426.enums.ProdutoStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "TBL_PRODUTO")
public class ProdutoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "Produto Nome")
    private String nome;
    @Column(name = "Produto Descricao")
    private String descricao;
    @Column(name = "Produto Preco")
    private double preco;
    @Column(name = "Produto Status")
    private ProdutoStatus produtoStatus;

    public ProdutoModel() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public ProdutoStatus getProdutoStatus() {
        return produtoStatus;
    }

    public void setProdutoStatus(ProdutoStatus produtoStatus) {
        this.produtoStatus = produtoStatus;
    }
}
