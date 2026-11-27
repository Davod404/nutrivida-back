package cl.duoc.nutrivida.paciente.controller;

import cl.duoc.nutrivida.paciente.dto.PacientePerfilRequest;
import cl.duoc.nutrivida.paciente.dto.PacientePerfilResponse;
import cl.duoc.nutrivida.paciente.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    @GetMapping("/me")
    public ResponseEntity<PacientePerfilResponse> miPerfil(Authentication auth) {
        return ResponseEntity.ok(pacienteService.obtenerPerfil(auth.getName()));
    }

    @PutMapping("/me")
    public ResponseEntity<PacientePerfilResponse> actualizarMiPerfil(
            Authentication auth, 
            @RequestBody PacientePerfilRequest req
    ) {
        return ResponseEntity.ok(pacienteService.actualizarPerfil(auth.getName(), req));
    }
}