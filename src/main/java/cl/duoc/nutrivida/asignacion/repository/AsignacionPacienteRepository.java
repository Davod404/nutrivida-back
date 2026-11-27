package cl.duoc.nutrivida.asignacion.repository;

import cl.duoc.nutrivida.asignacion.model.AsignacionPaciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AsignacionPacienteRepository extends JpaRepository<AsignacionPaciente, Long> {

    List<AsignacionPaciente> findByPacienteId(Long pacienteId);

    List<AsignacionPaciente> findByNutricionistaId(Long nutricionistaId);

    Optional<AsignacionPaciente> findByPacienteIdAndEstado(Long pacienteId, String estado);

    List<AsignacionPaciente> findByNutricionistaIdAndEstado(Long nutricionistaId, String estado);
}