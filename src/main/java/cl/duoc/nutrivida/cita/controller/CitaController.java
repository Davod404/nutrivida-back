package cl.duoc.nutrivida.cita.controller;

import cl.duoc.nutrivida.cita.dto.CitaRequest;
import cl.duoc.nutrivida.cita.model.Cita;
import cl.duoc.nutrivida.cita.repository.CitaRepository;
import cl.duoc.nutrivida.cita.service.CitaService;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;
    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final NutricionistaRepository nutricionistaRepository;

    @GetMapping("/todas")
    public ResponseEntity<List<Cita>> todasLasCitas() {
        return ResponseEntity.ok(citaRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Cita> agendar(@RequestBody CitaRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        var paciente = pacienteRepository.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("El usuario logueado no es un paciente"));

        Cita nuevaCita = citaService.agendarCita(paciente.getId(), request);
        return ResponseEntity.ok(nuevaCita);
    }

    @GetMapping("/mis-citas")
    public ResponseEntity<List<Cita>> misCitas(@AuthenticationPrincipal UserDetails userDetails) {
        var paciente = pacienteRepository.findByUsuarioEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("El usuario logueado no es un paciente"));

        return ResponseEntity.ok(citaRepository.findByPacienteIdOrderByFechaHoraDesc(paciente.getId()));
    }

    @GetMapping("/agenda")
    public ResponseEntity<List<Cita>> agendaNutricionista(@AuthenticationPrincipal UserDetails userDetails) {
        var nutricionista = nutricionistaRepository.findByUsuarioEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("El usuario logueado no es un nutricionista"));

        return ResponseEntity.ok(citaRepository.findByNutricionistaIdOrderByFechaHoraAsc(nutricionista.getId()));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Cita> cambiarEstado(
            @PathVariable Long id,
            @RequestParam String nuevoEstado,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        Cita citaActualizada = citaService.actualizarEstado(id, nuevoEstado, userDetails.getUsername());
        return ResponseEntity.ok(citaActualizada);
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<Cita> cancelar(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        Cita citaCancelada = citaService.cancelarCita(id, userDetails.getUsername());
        return ResponseEntity.ok(citaCancelada);
    }
}