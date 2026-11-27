package cl.duoc.nutrivida.usuario.service;

import cl.duoc.nutrivida.usuario.dto.UsuarioRequest;
import cl.duoc.nutrivida.usuario.dto.UsuarioResponse;
import cl.duoc.nutrivida.usuario.model.Usuario;
import cl.duoc.nutrivida.usuario.repository.UsuarioRepository;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PacienteRepository pacienteRepository;

    @Mock
    private NutricionistaRepository nutricionistaRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void crear_DebeCrearUsuarioYPaciente() {
        UsuarioRequest request = new UsuarioRequest();
        request.setUsername("nuevo");
        request.setEmail("nuevo@correo.cl");
        request.setPassword("123456");
        request.setTelefono("+56912345678");
        request.setRol("Paciente");
        request.setNombre("Nuevo");
        request.setApellido("Paciente");

        when(usuarioRepository.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode("123456")).thenReturn("hash_encriptado");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UsuarioResponse response = usuarioService.crear(request);

        assertNotNull(response);
        assertEquals("nuevo", response.getUsername());
        assertEquals("Paciente", response.getRol());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
        verify(pacienteRepository, times(1)).save(any());
    }

    @Test
    void crear_DebeLanzarExcepcionSiEmailExiste() {
        UsuarioRequest request = new UsuarioRequest();
        request.setEmail("existente@correo.cl");

        when(usuarioRepository.findByEmail(request.getEmail())).thenReturn(Optional.of(new Usuario()));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            usuarioService.crear(request);
        });

        assertEquals("Email ya registrado", exception.getMessage());
    }
}