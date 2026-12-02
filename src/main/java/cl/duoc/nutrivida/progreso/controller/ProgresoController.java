package cl.duoc.nutrivida.progreso.controller;

import cl.duoc.nutrivida.progreso.dto.ProgresoRequest;
import cl.duoc.nutrivida.progreso.model.ProgresoMedicion;
import cl.duoc.nutrivida.progreso.service.ProgresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/progreso")
@RequiredArgsConstructor
public class ProgresoController {

    private final ProgresoService progresoService;

    @GetMapping("/mi-progreso")
    public ResponseEntity<List<ProgresoMedicion>> miProgreso(Authentication auth) {
        return ResponseEntity.ok(progresoService.listarPorPacienteEmail(auth.getName()));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<ProgresoMedicion>> progresoPorPaciente(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(progresoService.listarPorPacienteId(pacienteId));
    }

    @PostMapping
    public ResponseEntity<ProgresoMedicion> crear(@RequestBody ProgresoRequest request, Authentication auth) {
        return ResponseEntity.ok(progresoService.crearMedicion(request, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgresoMedicion> actualizar(@PathVariable Long id, @RequestBody ProgresoRequest request) {
        return ResponseEntity.ok(progresoService.actualizarMedicion(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        progresoService.eliminarMedicion(id);
        return ResponseEntity.ok(Map.of("message", "Medición eliminada correctamente"));
    }
}