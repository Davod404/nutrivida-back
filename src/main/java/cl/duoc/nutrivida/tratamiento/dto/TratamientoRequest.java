package cl.duoc.nutrivida.tratamiento.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TratamientoRequest {
    private Long pacienteId;
    private String servicioCodigo;
    private String tituloPlan;
    private Integer caloriasDiarias;
    private String objetivo;
    private String consejoNutricionista;
    private String comidasJson;
    private LocalDate fechaFin;
    private String estado;
}