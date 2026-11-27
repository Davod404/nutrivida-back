package cl.duoc.nutrivida.nutricionista.repository;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutricionistaRepository extends JpaRepository<Nutricionista, Long> {

    Optional<Nutricionista> findByUsuarioId(Long usuarioId);

    Optional<Nutricionista> findByUsuarioEmail(String email);
}