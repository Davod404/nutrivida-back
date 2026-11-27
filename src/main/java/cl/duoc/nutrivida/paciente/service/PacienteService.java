package cl.duoc.nutrivida.paciente.service;

import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.paciente.dto.PacientePerfilRequest;
import cl.duoc.nutrivida.paciente.dto.PacientePerfilResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacientePerfilResponse obtenerPerfil(String email) {
        Paciente p = pacienteRepository.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        return mapearPerfil(p);
    }

    public PacientePerfilResponse actualizarPerfil(String email, PacientePerfilRequest req) {
        Paciente p = pacienteRepository.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        
        if (req.getNombre() != null) p.setNombre(req.getNombre());
        if (req.getApellido() != null) p.setApellido(req.getApellido());
        if (req.getFechaNacimiento() != null) p.setFechaNacimiento(req.getFechaNacimiento());
        if (req.getObjetivoNutricional() != null) p.setObjetivoNutricional(req.getObjetivoNutricional());
        
        return mapearPerfil(pacienteRepository.save(p));
    }

    private PacientePerfilResponse mapearPerfil(Paciente p) {
        PacientePerfilResponse res = new PacientePerfilResponse();
        res.setId(p.getId());
        res.setNombre(p.getNombre());
        res.setApellido(p.getApellido());
        res.setEmail(p.getUsuario().getEmail());
        res.setFechaNacimiento(p.getFechaNacimiento());
        res.setObjetivoNutricional(p.getObjetivoNutricional());
        return res;
    }
}