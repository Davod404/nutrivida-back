package cl.duoc.nutrivida.progreso.model;

import cl.duoc.nutrivida.paciente.model.Paciente;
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
@Table(name = "progreso_mediciones")
public class ProgresoMedicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @Column(name = "fecha_medicion", nullable = false)
    private LocalDate fechaMedicion;

    @Column(name = "peso_kg", nullable = false)
    private Double pesoKg;

    @Column(name = "talla_cm", nullable = false)
    private Double tallaCm;

    @Column(name = "cintura_cm")
    private Double cinturaCm;

    @Column(name = "imc")
    private Double imc;

    @Column(name = "peso_objetivo_kg")
    private Double pesoObjetivoKg;

    @Column(length = 255)
    private String observaciones;

    @PrePersist
    @PreUpdate
    protected void calcularCampos() {
        if (this.fechaMedicion == null) {
            this.fechaMedicion = LocalDate.now();
        }
        if (this.pesoKg != null && this.tallaCm != null && this.tallaCm > 0) {
            double tallaMetros = this.tallaCm / 100.0;
            double valorImc = this.pesoKg / (tallaMetros * tallaMetros);
            this.imc = Math.round(valorImc * 10.0) / 10.0;
        }
    }
}