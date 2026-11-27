package cl.duoc.nutrivida.servicio.controller;

import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import cl.duoc.nutrivida.servicio.repository.ServicioNutricionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioNutricionalRepository servicioRepository;

    @GetMapping
    public ResponseEntity<List<ServicioNutricional>> listar(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String modalidad
    ) {
        if (tipo != null) {
            return ResponseEntity.ok(servicioRepository.findByTipo(tipo));
        }
        if (modalidad != null) {
            return ResponseEntity.ok(servicioRepository.findByModalidadContaining(modalidad));
        }
        return ResponseEntity.ok(servicioRepository.findAll());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ServicioNutricional> obtener(@PathVariable String codigo) {
        return servicioRepository.findById(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}