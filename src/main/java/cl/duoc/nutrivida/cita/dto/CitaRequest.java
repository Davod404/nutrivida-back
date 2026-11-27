package cl.duoc.nutrivida.cita.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CitaRequest {
    private String servicioCodigo;
    private Long nutricionistaId;
    private LocalDateTime fechaHora;
    private String motivo;
}