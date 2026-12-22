package com.aike.controle_financeiro.controller;

import com.aike.controle_financeiro.model.Usuario;
import com.aike.controle_financeiro.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioService service;

    public AuthController(UsuarioService service) {
        this.service = service;
    }
    @PostMapping("/registrar")
    public Usuario registrar(@RequestBody Usuario novoUsuario){
        return service.registrar(novoUsuario);
    }
    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario credenciais){
        return service.autenticar(credenciais.getLogin(), credenciais.getSenhaHash());
    }
    @PutMapping("/perfil/{id}")
    public Usuario perfilId(@PathVariable Long id, @RequestBody Usuario dadosNovos){
        return service.atualizarPerfil(id, dadosNovos);
    }

}
