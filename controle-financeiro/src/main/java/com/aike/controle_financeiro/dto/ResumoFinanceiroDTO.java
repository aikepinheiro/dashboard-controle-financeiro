package com.aike.controle_financeiro.dto;

public class ResumoFinanceiroDTO {

    private Double totalReceita;
    private Double totalDespesas;
    private Double saldoAtual;

    public ResumoFinanceiroDTO(Double totalReceita, Double totalDespesas, Double saldoAtual) {
        this.totalReceita = totalReceita;
        this.totalDespesas = totalDespesas;
        this.saldoAtual = saldoAtual;
    }

    public Double getTotalReceita() {
        return totalReceita;
    }

    public Double getTotalDespesas() {
        return totalDespesas;
    }

    public Double getSaldoAtual() {
        return saldoAtual;
    }
}


