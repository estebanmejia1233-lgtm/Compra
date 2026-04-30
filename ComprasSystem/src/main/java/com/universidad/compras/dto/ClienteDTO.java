package com.universidad.compras.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String correo;
    private LocalDateTime fecha;
    private Boolean activo;
}
