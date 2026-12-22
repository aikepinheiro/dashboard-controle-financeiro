package com.aike.controle_financeiro.service;

import com.aike.controle_financeiro.model.Usuario;
import com.aike.controle_financeiro.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Usuario registrar(Usuario novoUsuario) {
        if (novoUsuario.getNome() == null || novoUsuario.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome é obrigatório!");
        }
        if (novoUsuario.getLogin() == null || novoUsuario.getLogin().isBlank()) {
            throw new IllegalArgumentException("O login é obrigatório!");
        }
        if (novoUsuario.getEmail() == null || novoUsuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("O e-mail é obrigatório!");
        }
        if (novoUsuario.getSenhaHash() == null || novoUsuario.getSenhaHash().isBlank()) {
            throw new IllegalArgumentException("A senha é obrigatória!");
        }

        if (usuarioRepository.findByLogin(novoUsuario.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Este usuário já está em uso!");
        }
        if (usuarioRepository.findByEmail(novoUsuario.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Este e-mail já está cadastrado!");
        }

        novoUsuario.setId(null); // Garante que o banco gere um novo ID
        novoUsuario.setSenhaHash(passwordEncoder.encode(novoUsuario.getSenhaHash()));

        return usuarioRepository.save(novoUsuario);
    }

    public Usuario autenticar(String login, String senha) {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("Usuário ou senha inválidos!"));

        if (!passwordEncoder.matches(senha, usuario.getSenhaHash())) {
            throw new IllegalArgumentException("Usuário ou senha inválidos!");
        }

        return usuario;
    }

    public Usuario atualizarPerfil(Long id, Usuario dadosNovos) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado!"));

        if (dadosNovos.getNome() != null && !dadosNovos.getNome().isBlank()) {
            usuario.setNome(dadosNovos.getNome());
        }
        if (dadosNovos.getFotoUrl() != null) {
            usuario.setFotoUrl(dadosNovos.getFotoUrl());
        }

        return usuarioRepository.save(usuario);
    }
}