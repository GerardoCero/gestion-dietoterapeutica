package com.uacm.gestion_dietoterapeutica.repository;

import com.uacm.gestion_dietoterapeutica.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}