package cl.duoc.nutrivida.tratamiento.model;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tratamientos_paciente")
public class TratamientoPaciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "servicio_codigo", nullable = false)
    private ServicioNutricional servicio;

    @ManyToOne
    @JoinColumn(name = "nutricionista_id", nullable = false)
    private Nutricionista nutricionista;

    @Column(name = "titulo_plan", nullable = false, length = 120)
    private String tituloPlan;

    @Column(name = "calorias_diarias")
    private Integer caloriasDiarias;

    @Column(name = "objetivo", length = 255)
    private String objetivo;

    @Column(name = "consejo_nutricionista", length = 500)
    private String consejoNutricionista;

    @Column(name = "comidas_json", columnDefinition = "TEXT")
    private String comidasJson;

    @Column(name = "vasos_hidratacion")
    private Integer vasosHidratacion;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(nullable = false, length = 20)
    private String estado;

    @PrePersist
    protected void onCreate() {
        if (this.fechaInicio == null) {
            this.fechaInicio = LocalDate.now();
        }
        if (this.estado == null) {
            this.estado = "En curso";
        }
        if (this.vasosHidratacion == null) {
            this.vasosHidratacion = 0;
        }
    }
}