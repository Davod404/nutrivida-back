package cl.duoc.nutrivida.usuario.dto;

import lombok.Data;

@Data
public class UsuarioRequest {
    private String username;
    private String email;
    private String password;
    private String telefono;
    private String rol;
    private String nombre;
    private String apellido;
}