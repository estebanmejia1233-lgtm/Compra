package com.universidad.compras.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {

    private Long id;
    private String username;
    private String correo;
    private String nombreCompleto;
    private String rol;
    private String token;
    private String mensaje;
}
