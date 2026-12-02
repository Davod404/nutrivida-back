package cl.duoc.nutrivida.tratamiento.controller;

import cl.duoc.nutrivida.tratamiento.dto.TratamientoRequest;
import cl.duoc.nutrivida.tratamiento.model.TratamientoPaciente;
import cl.duoc.nutrivida.tratamiento.service.TratamientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tratamientos")
@RequiredArgsConstructor
public class TratamientoController {

    private final TratamientoService tratamientoService;

    @GetMapping
    public ResponseEntity<List<TratamientoPaciente>> listarTodos() {
        return ResponseEntity.ok(tratamientoService.listarTodos());
    }

    @GetMapping("/mis-planes")
    public ResponseEntity<List<TratamientoPaciente>> misPlanes(Authentication auth) {
        return ResponseEntity.ok(tratamientoService.listarPorPacienteEmail(auth.getName()));
    }

    @GetMapping("/nutricionista")
    public ResponseEntity<List<TratamientoPaciente>> planesNutricionista(Authentication auth) {
        return ResponseEntity.ok(tratamientoService.listarPorNutricionistaEmail(auth.getName()));
    }

    @PostMapping
    public ResponseEntity<TratamientoPaciente> crear(@RequestBody TratamientoRequest request, Authentication auth) {
        return ResponseEntity.ok(tratamientoService.crearPlan(request, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TratamientoPaciente> actualizar(@PathVariable Long id, @RequestBody TratamientoRequest request) {
        return ResponseEntity.ok(tratamientoService.actualizarPlan(id, request));
    }

    @PutMapping("/{id}/hidratacion")
    public ResponseEntity<TratamientoPaciente> actualizarHidratacion(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer vasos = body.getOrDefault("vasos", 0);
        return ResponseEntity.ok(tratamientoService.actualizarHidratacion(id, vasos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        tratamientoService.eliminarPlan(id);
        return ResponseEntity.ok(Map.of("message", "Plan alimenticio eliminado correctamente"));
    }
}