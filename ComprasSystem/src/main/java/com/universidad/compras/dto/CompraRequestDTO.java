package com.universidad.compras.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompraRequestDTO {

    private Long idCliente;
    private List<ItemCompraDTO> items;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ItemCompraDTO {
        private Long idProducto;
        private Integer cantidad;
        private BigDecimal descuentoPorcentaje; // Descuento porcentual opcional
    }
}
