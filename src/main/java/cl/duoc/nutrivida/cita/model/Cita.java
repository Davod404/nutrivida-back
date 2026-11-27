package cl.duoc.nutrivida.cita.model;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "nutricionista_id", nullable = false)
    private Nutricionista nutricionista;

    @ManyToOne
    @JoinColumn(name = "servicio_codigo", nullable = false)
    private ServicioNutricional servicio;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(length = 255)
    private String motivo;
}