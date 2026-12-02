package cl.duoc.nutrivida.progreso.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ProgresoRequest {
    private Long pacienteId;
    private LocalDate fechaMedicion;
    private Double pesoKg;
    private Double tallaCm;
    private Double cinturaCm;
    private Double pesoObjetivoKg;
    private String observaciones;
}