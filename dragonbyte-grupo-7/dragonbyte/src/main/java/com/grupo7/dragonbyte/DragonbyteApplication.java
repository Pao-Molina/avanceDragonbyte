package com.grupo7.dragonbyte;

import com.grupo7.dragonbyte.model.entity.Usuario;
import com.grupo7.dragonbyte.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DragonbyteApplication {

    public static void main(String[] args) {
        SpringApplication.run(DragonbyteApplication.class, args);
    }

    @Bean
    public CommandLineRunner poblarBaseDeDatos(UsuarioRepository usuarioRepository) {
        return args -> {
            System.out.println("Iniciando la inserción de datos de prueba...");

            Usuario usuario = new Usuario();
            
            usuario.setNombre("Juan");
            usuario.setApellido("Gomez");
            usuario.setGenero("Masculino");
            usuario.setEdad(28);
            usuario.setEmail("juan.gomez@email.com");
            usuario.setPassword("MiPasswordSecreto123");
            
            usuarioRepository.save(usuario);

            System.out.println("¡Usuario " + usuario.getNombre() + " " + usuario.getApellido() + " guardado exitosamente!");
        };
    }
}