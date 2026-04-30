package com.universidad.compras.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompraResponseDTO {

    private Long id;
    private Long idCliente;
    private String cliente;
    private LocalDateTime fecha;
    private BigDecimal subtotal;
    private BigDecimal descuentoTotal;
    private BigDecimal iva;
    private BigDecimal total;
    private String estado;
    private List<DetalleCompraDTO> detalles;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DetalleCompraDTO {
        private Long id;
        private Long idProducto;
        private String producto;
        private Integer cantidad;
        private BigDecimal valorUnitario;
        private BigDecimal valor;
        private BigDecimal descuento;
    }
}
