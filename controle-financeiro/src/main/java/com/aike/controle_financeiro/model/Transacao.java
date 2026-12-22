package com.aike.controle_financeiro.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transacoes")
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private Double valor;
    private String tipo;
    private String categoria;
    private LocalDate data;
    private Boolean fixa;
    private Integer mesesDuracao;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuarioId;

    public Transacao() {
    }

    public Transacao(Long id, String descricao, Double valor, String tipo, String categoria, LocalDate data, Boolean fixa) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.categoria = categoria;
        this.data = data;
        this.fixa = fixa;
    }

    public Transacao(Long id, String descricao, Double valor, String tipo, String categoria, LocalDate data, Boolean fixa, Integer mesesDuracao) {
        this(id, descricao, valor, tipo, categoria, data, fixa);
        this.mesesDuracao = mesesDuracao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Boolean getFixa() {
        return fixa;
    }

    public void setFixa(Boolean fixa) {
        this.fixa = fixa;
    }

    public Integer getMesesDuracao() {
        return mesesDuracao;
    }

    public void setMesesDuracao(Integer mesesDuracao) {
        this.mesesDuracao = mesesDuracao;
    }

    public Usuario getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Usuario usuarioId) {
        this.usuarioId = usuarioId;
    }
}