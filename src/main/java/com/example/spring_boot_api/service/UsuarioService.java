package com.example.spring_boot_api.service;

import com.example.spring_boot_api.model.Usuario;
import com.example.spring_boot_api.model.Role;
import com.example.spring_boot_api.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // Injeção via construtor
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Listar todos os usuários
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // Buscar usuário por ID
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    // Buscar usuário por username (login)
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    // Criar ou atualizar usuário (com senha criptografada)
    public Usuario salvar(Usuario usuario) {
        // Criptografa a senha antes de salvar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    // Deletar usuário por ID
    public void deletar(Long id) {
        usuarioRepository.deleteById(id);
    }

    // Verificar se já existe um usuário com determinado username
    public boolean existePorUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }

    // Listar todos os usuários com role ADMIN
    public List<Usuario> listarAdmins() {
        return usuarioRepository.findByRole(Role.ROLE_ADMIN);
    }

    // Listar todos os usuários com role USER
    public List<Usuario> listarUsers() {
        return usuarioRepository.findByRole(Role.ROLE_USER);
    }
}