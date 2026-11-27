package cl.duoc.nutrivida.cita.service;

import cl.duoc.nutrivida.cita.dto.CitaRequest;
import cl.duoc.nutrivida.cita.model.Cita;
import cl.duoc.nutrivida.cita.repository.CitaRepository;
import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import cl.duoc.nutrivida.servicio.repository.ServicioNutricionalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CitaServiceTest {

    @Mock
    private CitaRepository citaRepository;

    @Mock
    private PacienteRepository pacienteRepository;

    @Mock
    private NutricionistaRepository nutricionistaRepository;

    @Mock
    private ServicioNutricionalRepository servicioRepository;

    @InjectMocks
    private CitaService citaService;

    @Test
    void agendarCita_DebeCrearCitaExitosamente() {
        Long pacienteId = 1L;
        CitaRequest request = new CitaRequest();
        request.setServicioCodigo("CN001");
        request.setNutricionistaId(1L);
        request.setFechaHora(LocalDateTime.now().plusDays(1));
        request.setMotivo("Consulta");

        Paciente paciente = new Paciente();
        paciente.setId(pacienteId);

        Nutricionista nutricionista = new Nutricionista();
        nutricionista.setId(1L);

        ServicioNutricional servicio = new ServicioNutricional();
        servicio.setCodigo("CN001");

        when(pacienteRepository.findById(pacienteId)).thenReturn(Optional.of(paciente));
        when(nutricionistaRepository.findById(1L)).thenReturn(Optional.of(nutricionista));
        when(servicioRepository.findById("CN001")).thenReturn(Optional.of(servicio));
        when(citaRepository.existsByNutricionistaIdAndFechaHora(anyLong(), any(LocalDateTime.class))).thenReturn(false);
        when(citaRepository.save(any(Cita.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.agendarCita(pacienteId, request);

        assertNotNull(resultado);
        assertEquals("Pendiente", resultado.getEstado());
        assertEquals(paciente, resultado.getPaciente());
        assertEquals(nutricionista, resultado.getNutricionista());
        assertEquals(servicio, resultado.getServicio());
        verify(citaRepository, times(1)).save(any(Cita.class));
    }

    @Test
    void agendarCita_DebeLanzarExcepcionSiPacienteNoExiste() {
        Long pacienteId = 99L;
        CitaRequest request = new CitaRequest();
        request.setNutricionistaId(1L);

        when(pacienteRepository.findById(pacienteId)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            citaService.agendarCita(pacienteId, request);
        });

        assertEquals("Paciente no encontrado", exception.getMessage());
    }

    @Test
    void agendarCita_DebeLanzarExcepcionSiHorarioOcupado() {
        Long pacienteId = 1L;
        CitaRequest request = new CitaRequest();
        request.setServicioCodigo("CN001");
        request.setNutricionistaId(1L);
        request.setFechaHora(LocalDateTime.now().plusDays(1));

        Paciente paciente = new Paciente();
        paciente.setId(pacienteId);

        Nutricionista nutricionista = new Nutricionista();
        nutricionista.setId(1L);

        ServicioNutricional servicio = new ServicioNutricional();
        servicio.setCodigo("CN001");

        when(pacienteRepository.findById(pacienteId)).thenReturn(Optional.of(paciente));
        when(nutricionistaRepository.findById(1L)).thenReturn(Optional.of(nutricionista));
        when(servicioRepository.findById("CN001")).thenReturn(Optional.of(servicio));
        when(citaRepository.existsByNutricionistaIdAndFechaHora(anyLong(), any(LocalDateTime.class))).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            citaService.agendarCita(pacienteId, request);
        });

        assertEquals("El nutricionista ya tiene una cita en este horario", exception.getMessage());
    }
}