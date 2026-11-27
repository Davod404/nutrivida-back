package cl.duoc.nutrivida.servicio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "servicios_nutricionales")
public class ServicioNutricional {

    @Id
    @Column(length = 10)
    private String codigo;

    @NotBlank
    @Column(nullable = false, length = 30)
    private String tipo;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 20)
    private String duracion;

    @Column(length = 50)
    private String modalidad;

    @Column(length = 50)
    private String profesional;

    @NotNull
    @Column(nullable = false)
    private Integer precio;

    @Column(length = 500)
    private String descripcion;
}