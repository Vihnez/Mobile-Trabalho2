package br.ufpr.oscar.config;

import br.ufpr.oscar.model.Usuario;
import br.ufpr.oscar.model.Voto;
import br.ufpr.oscar.repository.UsuarioRepository;
import br.ufpr.oscar.repository.VotoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, VotoRepository votoRepository) {
        return args -> {
            if (usuarioRepository.count() == 0) {
                // 1. Usuario com voto ja confirmado (requisito do enunciado)
                Usuario admin = new Usuario("admin", "1234");
                admin.setToken(42);
                admin = usuarioRepository.save(admin);

                votoRepository.save(new Voto(
                    admin,
                    "1",
                    "Piratas do Caribe",
                    "1",
                    "James Cameron"
                ));

                // 2 e 3. Usuarios disponiveis para testes de votacao
                usuarioRepository.save(new Usuario("vitor", "1234"));
                usuarioRepository.save(new Usuario("maria", "1234"));

                // 4 e 5. Dois usuarios nunca usados e sem votos (requisito do enunciado)
                usuarioRepository.save(new Usuario("joao", "1234"));
                usuarioRepository.save(new Usuario("ana", "1234"));
            }
        };
    }
}
