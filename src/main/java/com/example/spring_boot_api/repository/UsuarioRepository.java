package com.example.spring_boot_api.repository;

import com.example.spring_boot_api.model.Usuario;
import com.example.spring_boot_api.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar usuário pelo username (login)
    Optional<Usuario> findByUsername(String username);

    // Verificar se já existe um usuário com determinado username
    boolean existsByUsername(String username);

    List<Usuario> findByRole(Role role);
}