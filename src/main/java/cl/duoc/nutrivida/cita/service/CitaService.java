package cl.duoc.nutrivida.cita.service;

import cl.duoc.nutrivida.cita.dto.CitaRequest;
import cl.duoc.nutrivida.cita.model.Cita;
import cl.duoc.nutrivida.cita.repository.CitaRepository;
import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import cl.duoc.nutrivida.servicio.repository.ServicioNutricionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final NutricionistaRepository nutricionistaRepository;
    private final ServicioNutricionalRepository servicioRepository;

    public Cita agendarCita(Long pacienteId, CitaRequest request) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Nutricionista nutricionista = nutricionistaRepository.findById(request.getNutricionistaId())
            .orElseThrow(() -> new RuntimeException("Nutricionista no encontrado"));

        ServicioNutricional servicio = servicioRepository.findById(request.getServicioCodigo())
            .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        if (citaRepository.existsByNutricionistaIdAndFechaHora(nutricionista.getId(), request.getFechaHora())) {
            throw new RuntimeException("El nutricionista ya tiene una cita en este horario");
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setNutricionista(nutricionista);
        cita.setServicio(servicio);
        cita.setFechaHora(request.getFechaHora());
        cita.setMotivo(request.getMotivo());
        cita.setEstado("Pendiente");

        return citaRepository.save(cita);
    }

    public Cita actualizarEstado(Long citaId, String nuevoEstado, String emailNutricionista) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        if (!cita.getNutricionista().getUsuario().getEmail().equals(emailNutricionista)) {
            throw new RuntimeException("No tienes permiso para modificar esta cita");
        }

        cita.setEstado(nuevoEstado);
        return citaRepository.save(cita);
    }

    public Cita cancelarCita(Long citaId, String emailPaciente) {
        Cita cita = citaRepository.findById(citaId)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        if (!cita.getPaciente().getUsuario().getEmail().equals(emailPaciente)) {
            throw new RuntimeException("No tienes permiso para cancelar esta cita");
        }

        cita.setEstado("Cancelada");
        return citaRepository.save(cita);
    }
}