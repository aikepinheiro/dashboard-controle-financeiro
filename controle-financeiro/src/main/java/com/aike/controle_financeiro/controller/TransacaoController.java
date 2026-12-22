package com.aike.controle_financeiro.controller;

import com.aike.controle_financeiro.dto.ResumoFinanceiroDTO;
import com.aike.controle_financeiro.model.Transacao;
import com.aike.controle_financeiro.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final TransacaoService service;

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transacao> listar() {
        return service.listarTodas();
    }

    @GetMapping("/saldo")
    public Double mostrarSaldo() {
        return service.calcularSaldo();
    }

    @PostMapping
    public Transacao cadastrar(@RequestBody Transacao novaTransacao) {
        return service.criar(novaTransacao);
    }

    @DeleteMapping("/{id}")
    public String deleter(@PathVariable Long id) {
        boolean apagou = service.deletar(id);
        if (apagou) {
            return "Transação " + id + " removida com sucesso!";
        } else {
            return "Transação " + id + " não encontrada";
        }
    }

    @GetMapping("/resumo")
    public ResumoFinanceiroDTO resumo() {
        return service.gerarResumo();
    }

    @PostMapping("/fixa/aplicar")
    public String aplicarFixas() {
        int quantidade = service.aplicarTransacoesFixa();
        return quantidade + "Transações fixas lançada com sucesso!";
    }

    @GetMapping("/resumo-periodo")
    public Map<String, Object> resumoPeriodo(@RequestParam int ano, @RequestParam int mes) {
        return service.resumoAteMes(ano, mes);
    }
    @GetMapping("/resumo-mensal")
    public Map<String, Object> resumoMensal(@RequestParam int ano, @RequestParam int mes) {
        return service.resumoDoMes(ano, mes);
    }
    @PutMapping("/{id}")
    public Transacao atualizar(@PathVariable Long id, @RequestBody Transacao transacaoAtualizada) {
        return service.atualizar(id, transacaoAtualizada);
    }
}