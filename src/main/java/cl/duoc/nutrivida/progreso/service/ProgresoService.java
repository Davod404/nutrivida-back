package cl.duoc.nutrivida.progreso.service;

import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.progreso.dto.ProgresoRequest;
import cl.duoc.nutrivida.progreso.model.ProgresoMedicion;
import cl.duoc.nutrivida.progreso.repository.ProgresoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgresoService {

    private final ProgresoRepository progresoRepo;
    private final PacienteRepository pacienteRepo;

    public List<ProgresoMedicion> listarPorPacienteEmail(String email) {
        Paciente paciente = pacienteRepo.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        return progresoRepo.findByPacienteIdOrderByFechaMedicionAscIdAsc(paciente.getId());
    }

    public List<ProgresoMedicion> listarPorPacienteId(Long pacienteId) {
        return progresoRepo.findByPacienteIdOrderByFechaMedicionAscIdAsc(pacienteId);
    }

    public ProgresoMedicion crearMedicion(ProgresoRequest req, String emailUsuario) {
        Paciente paciente;
        if (req.getPacienteId() != null) {
            paciente = pacienteRepo.findById(req.getPacienteId())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        } else {
            paciente = pacienteRepo.findByUsuarioEmail(emailUsuario)
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        }

        if (req.getPesoKg() == null || req.getTallaCm() == null || req.getTallaCm() <= 0) {
            throw new RuntimeException("Peso y talla válidos son obligatorios");
        }

        ProgresoMedicion medicion = new ProgresoMedicion();
        medicion.setPaciente(paciente);
        medicion.setFechaMedicion(req.getFechaMedicion() != null ? req.getFechaMedicion() : LocalDate.now());
        medicion.setPesoKg(req.getPesoKg());
        medicion.setTallaCm(req.getTallaCm());
        medicion.setCinturaCm(req.getCinturaCm());
        medicion.setPesoObjetivoKg(req.getPesoObjetivoKg());
        medicion.setObservaciones(req.getObservaciones());

        return progresoRepo.save(medicion);
    }

    public ProgresoMedicion actualizarMedicion(Long id, ProgresoRequest req) {
        ProgresoMedicion medicion = progresoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Medición no encontrada"));

        if (req.getFechaMedicion() != null) medicion.setFechaMedicion(req.getFechaMedicion());
        if (req.getPesoKg() != null) medicion.setPesoKg(req.getPesoKg());
        if (req.getTallaCm() != null) medicion.setTallaCm(req.getTallaCm());
        if (req.getCinturaCm() != null) medicion.setCinturaCm(req.getCinturaCm());
        if (req.getPesoObjetivoKg() != null) medicion.setPesoObjetivoKg(req.getPesoObjetivoKg());
        if (req.getObservaciones() != null) medicion.setObservaciones(req.getObservaciones());

        return progresoRepo.save(medicion);
    }

    public void eliminarMedicion(Long id) {
        if (!progresoRepo.existsById(id)) {
            throw new RuntimeException("Medición no encontrada");
        }
        progresoRepo.deleteById(id);
    }
}