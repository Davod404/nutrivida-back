package cl.duoc.nutrivida.paciente.repository;

import cl.duoc.nutrivida.paciente.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Optional<Paciente> findByUsuarioId(Long usuarioId);

    @Query("SELECT p FROM Paciente p JOIN p.usuario u WHERE u.email = :email")
    Optional<Paciente> findByUsuarioEmail(@Param("email") String email);
}