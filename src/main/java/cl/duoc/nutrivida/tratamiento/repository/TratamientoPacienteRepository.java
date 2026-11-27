package cl.duoc.nutrivida.tratamiento.repository;

import cl.duoc.nutrivida.tratamiento.model.TratamientoPaciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TratamientoPacienteRepository extends JpaRepository<TratamientoPaciente, Long> {

    List<TratamientoPaciente> findByPacienteId(Long pacienteId);

    List<TratamientoPaciente> findByNutricionistaId(Long nutricionistaId);

    List<TratamientoPaciente> findByPacienteIdAndEstado(Long pacienteId, String estado);

    List<TratamientoPaciente> findByServicioCodigo(String servicioCodigo);
}