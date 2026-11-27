package cl.duoc.nutrivida.cita.repository;

import cl.duoc.nutrivida.cita.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByPacienteIdOrderByFechaHoraDesc(Long pacienteId);

    List<Cita> findByNutricionistaIdOrderByFechaHoraAsc(Long nutricionistaId);

    List<Cita> findByPacienteIdAndEstadoOrderByFechaHoraDesc(Long pacienteId, String estado);

    List<Cita> findByNutricionistaIdAndFechaHoraBetween(
            Long nutricionistaId,
            LocalDateTime desde,
            LocalDateTime hasta
    );

    boolean existsByNutricionistaIdAndFechaHora(Long nutricionistaId, LocalDateTime fechaHora);
}