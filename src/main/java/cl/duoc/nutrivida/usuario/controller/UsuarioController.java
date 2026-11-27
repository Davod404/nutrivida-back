package cl.duoc.nutrivida.usuario.controller;

import cl.duoc.nutrivida.usuario.dto.EstadoRequest;
import cl.duoc.nutrivida.usuario.dto.UsuarioRequest;
import cl.duoc.nutrivida.usuario.dto.UsuarioResponse;
import cl.duoc.nutrivida.usuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listar() {
        return ResponseEntity.ok(usuarioService.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizar(@PathVariable Long id, @RequestBody UsuarioRequest req) {
        return ResponseEntity.ok(usuarioService.actualizar(id, req));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<UsuarioResponse> cambiarEstado(@PathVariable Long id, @RequestBody EstadoRequest req) {
        return ResponseEntity.ok(usuarioService.cambiarEstado(id, req.getActivo()));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> crear(@RequestBody UsuarioRequest req) {
        return ResponseEntity.ok(usuarioService.crear(req));
    }
}