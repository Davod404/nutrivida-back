package cl.duoc.nutrivida.servicio.repository;

import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioNutricionalRepository extends JpaRepository<ServicioNutricional, String> {

    List<ServicioNutricional> findByTipo(String tipo);

    List<ServicioNutricional> findByModalidadContaining(String modalidad);
}