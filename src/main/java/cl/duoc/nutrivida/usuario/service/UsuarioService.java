package cl.duoc.nutrivida.usuario.service;

import cl.duoc.nutrivida.usuario.model.Usuario;
import cl.duoc.nutrivida.usuario.repository.UsuarioRepository;
import cl.duoc.nutrivida.usuario.dto.UsuarioRequest;
import cl.duoc.nutrivida.usuario.dto.UsuarioResponse;
import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final NutricionistaRepository nutricionistaRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream().map(this::mapear).collect(Collectors.toList());
    }

    public UsuarioResponse cambiarEstado(Long id, Boolean activo) {
        Usuario u = usuarioRepository.findById(id).orElseThrow();
        u.setActivo(activo);
        return mapear(usuarioRepository.save(u));
    }

    public UsuarioResponse crear(UsuarioRequest req) {
        if (usuarioRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email ya registrado");
        }

        Usuario u = new Usuario();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        u.setTelefono(req.getTelefono());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setRol(req.getRol());
        u.setActivo(true);
        usuarioRepository.save(u);

        if (req.getRol().equalsIgnoreCase("Paciente")) {
            Paciente p = new Paciente();
            p.setUsuario(u);
            p.setNombre(req.getNombre());
            p.setApellido(req.getApellido());
            pacienteRepository.save(p);
        } else if (req.getRol().equalsIgnoreCase("Nutricionista")) {
            Nutricionista n = new Nutricionista();
            n.setUsuario(u);
            n.setNombre(req.getNombre());
            n.setApellido(req.getApellido());
            n.setFechaContratacion(LocalDate.now());
            nutricionistaRepository.save(n);
        }

        return mapear(u);
    }

    public UsuarioResponse actualizar(Long id, UsuarioRequest req) {
        Usuario u = usuarioRepository.findById(id).orElseThrow();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        u.setTelefono(req.getTelefono());
        u.setRol(req.getRol());
        return mapear(usuarioRepository.save(u));
    }

    private UsuarioResponse mapear(Usuario u) {
        UsuarioResponse res = new UsuarioResponse();
        res.setId(u.getId());
        res.setUsername(u.getUsername());
        res.setEmail(u.getEmail());
        res.setTelefono(u.getTelefono());
        res.setRol(u.getRol());
        res.setActivo(u.getActivo());
        return res;
    }
}