package cl.duoc.nutrivida.nutricionista.controller;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nutricionistas")
@RequiredArgsConstructor
public class NutricionistaController {

    private final NutricionistaRepository nutricionistaRepository;

    @GetMapping
    public ResponseEntity<List<Nutricionista>> listar() {
        return ResponseEntity.ok(nutricionistaRepository.findAll());
    }
}