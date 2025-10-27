package com.example.encuestas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.example.encuestas.model.Usuario;
import com.example.encuestas.repository.UsuarioRepository;

@SpringBootApplication
public class EncuestasApplication {

    public static void main(String[] args) {
        SpringApplication.run(EncuestasApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UsuarioRepository usuarioRepository) {
        return args -> {
            Usuario u = new Usuario();
            u.setNombre("Alex");
            usuarioRepository.save(u);
            System.out.println("Usuario guardado en la DB: " + u.getNombre());
        };
    }
}
