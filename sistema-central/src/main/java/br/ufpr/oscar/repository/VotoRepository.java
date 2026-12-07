package br.ufpr.oscar.repository;

import br.ufpr.oscar.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByUsuarioId(Long usuarioId);
    Optional<Voto> findByUsuarioId(Long usuarioId);
}
