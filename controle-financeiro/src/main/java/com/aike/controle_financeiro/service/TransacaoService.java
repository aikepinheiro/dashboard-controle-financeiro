package com.aike.controle_financeiro.service;

import com.aike.controle_financeiro.model.Transacao;
import com.aike.controle_financeiro.model.Usuario;
import com.aike.controle_financeiro.repository.TransacaoRepository;
import com.aike.controle_financeiro.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final UsuarioRepository usuarioRepository;

    public TransacaoService(TransacaoRepository transacaoRepository, UsuarioRepository usuarioRepository) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Transacao criar(Transacao novaTransacao, Long usuarioId) {
        if (novaTransacao.getDescricao() == null || novaTransacao.getDescricao().isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória!");
        }
        if (novaTransacao.getValor() == null || novaTransacao.getValor() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero!");
        }

        // Busca e valida o dono real no banco
        Usuario dono = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado!"));

        novaTransacao.setId(null); // Garante que o banco gere um novo ID
        novaTransacao.setUsuarioId(usuarioId.getId()); // Força o vínculo com o dono autenticado

        return transacaoRepository.save(novaTransacao);
    }

    public List<Transacao> listarPorUsuario(Long usuarioId) {
        return transacaoRepository.findByUsuarioId(usuarioId);
    }

    public Transacao buscarPorId(Long id, Long usuarioId) {
        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transação não encontrada!"));

        // Trava de segurança: impede que um usuário veja a transação de outro
        if (!transacao.getUsuarioId().equals(usuarioId)) {
            throw new IllegalArgumentException("Acesso negado: esta transação não pertence a você!");
        }

        return transacao;
    }

    public Transacao atualizar(Long id, Transacao dadosNovos, Long usuarioId) {
        // Já aproveita o buscarPorId que valida existência e posse
        Transacao transacao = buscarPorId(id, usuarioId);

        if (dadosNovos.getDescricao() != null && !dadosNovos.getDescricao().isBlank()) {
            transacao.setDescricao(dadosNovos.getDescricao());
        }
        if (dadosNovos.getValor() != null && dadosNovos.getValor() > 0) {
            transacao.setValor(dadosNovos.getValor());
        }
        if (dadosNovos.getTipo() != null) {
            transacao.setTipo(dadosNovos.getTipo());
        }
        if (dadosNovos.getData() != null) {
            transacao.setData(dadosNovos.getData());
        }

        return transacaoRepository.save(transacao);
    }

    public void deletar(Long id, Long usuarioId) {
        // Já valida se existe e se pertence ao usuário antes de apagar
        Transacao transacao = buscarPorId(id, usuarioId);
        transacaoRepository.delete(transacao);
    }
}