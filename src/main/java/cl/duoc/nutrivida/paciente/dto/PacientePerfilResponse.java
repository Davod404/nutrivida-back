package cl.duoc.nutrivida.paciente.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PacientePerfilResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String objetivoNutricional;
}