package cl.duoc.nutrivida.progreso.repository;

import cl.duoc.nutrivida.progreso.model.ProgresoMedicion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgresoRepository extends JpaRepository<ProgresoMedicion, Long> {

    List<ProgresoMedicion> findByPacienteIdOrderByFechaMedicionAscIdAsc(Long pacienteId);
}