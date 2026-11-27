package cl.duoc.nutrivida.usuario.dto;

import lombok.Data;

@Data
public class UsuarioResponse {
    private Long id;
    private String username;
    private String email;
    private String telefono;
    private String rol;
    private Boolean activo;
}