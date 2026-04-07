package com.uacm.gestion_dietoterapeutica.config;

import com.uacm.gestion_dietoterapeutica.model.Rol;
import com.uacm.gestion_dietoterapeutica.model.Usuario;
import com.uacm.gestion_dietoterapeutica.repository.RolRepository;
import com.uacm.gestion_dietoterapeutica.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepo,
                                   RolRepository rolRepo,
                                   PasswordEncoder encoder) {
        return args -> {
            // 1. Crear Roles si no existen
            if (rolRepo.count() == 0) {
                rolRepo.save(new Rol(null, "ROLE_ADMIN"));
                rolRepo.save(new Rol(null, "ROLE_NUTRIOLOGO"));
                rolRepo.save(new Rol(null, "ROLE_COCINA"));
                System.out.println(">>> [LOG] Roles creados.");
            }

            // 2. Crear Admin por defecto (admin / 1234)
            if (usuarioRepo.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("1234")); // Encriptado
                admin.setRoles(Set.of(rolRepo.findByNombre("ROLE_ADMIN")));

                usuarioRepo.save(admin);
                System.out.println(">>> [LOG] Usuario admin (1234) creado.");
            }
        };
    }
}