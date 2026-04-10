package com.example.spring_boot_api.controller;

import com.example.spring_boot_api.model.Usuario;
import com.example.spring_boot_api.service.UsuarioService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController; // Marca uma classe como controller REST
import org.springframework.web.bind.annotation.RequestMapping; // Define o caminho base e/ou método HTTP para um controller ou método
import org.springframework.web.bind.annotation.RequestBody; // Injeta o corpo da requisição (JSON/XML) em um objeto Java
//import org.springframework.web.bind.annotation.PathVariable; // Injeta valores da URL (ex.: /usuarios/{id}) em parâmetros do método

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PatchMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@Valid @RequestBody Usuario usuario) {
        Usuario salvo = usuarioService.salvar(usuario);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }
}