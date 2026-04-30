package com.universidad.compras.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoDTO {

    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal valorUnitario;
    private Integer stock;
    private Boolean activo;
}
