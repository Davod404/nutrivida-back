package cl.duoc.nutrivida.auth.controller;

import cl.duoc.nutrivida.auth.dto.AuthResponse;
import cl.duoc.nutrivida.auth.dto.LoginRequest;
import cl.duoc.nutrivida.auth.dto.RegisterRequest;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.security.JwtService;
import cl.duoc.nutrivida.usuario.model.Usuario;
import cl.duoc.nutrivida.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final NutricionistaRepository nutricionistaRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(userDetails);

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail()).orElseThrow();

        return ResponseEntity.ok(new AuthResponse(token, usuario.getRol()));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setUsername(request.getEmail());
        usuario.setEmail(request.getEmail());
        usuario.setTelefono(request.getTelefono());
        usuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        usuario.setRol("Paciente");
        usuario.setActivo(true);

        usuarioRepository.save(usuario);

        Paciente paciente = new Paciente();
        paciente.setUsuario(usuario);
        paciente.setNombre(request.getNombre());
        paciente.setApellido(request.getApellido());

        pacienteRepository.save(paciente);

        UserDetails userDetails = userDetailsService.loadUserByUsername(usuario.getEmail());
        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(new AuthResponse(token, usuario.getRol()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> obtenerPerfil(@AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var response = new java.util.HashMap<String, Object>();
        response.put("id", usuario.getId());
        response.put("email", usuario.getEmail());
        response.put("rol", usuario.getRol());

        if (usuario.getRol().equals("Paciente")) {
            pacienteRepository.findByUsuarioId(usuario.getId()).ifPresent(p -> {
                response.put("nombre", p.getNombre());
                response.put("apellido", p.getApellido());
                response.put("pacienteId", p.getId());
            });
        } 
        else if (usuario.getRol().equals("Nutricionista")) {
            nutricionistaRepository.findByUsuarioId(usuario.getId()).ifPresent(n -> {
                response.put("nombre", n.getNombre());
                response.put("apellido", n.getApellido());
                response.put("nutricionistaId", n.getId());
            });
        }
        else {
            response.put("nombre", usuario.getUsername());
        }

        return ResponseEntity.ok(response);
    }
}