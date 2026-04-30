package com.universidad.compras.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "encabezado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Encabezado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(name = "subtotal", nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal = BigDecimal.ZERO;

    @Column(name = "descuento_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal descuentoTotal = BigDecimal.ZERO;

    @Column(name = "iva", nullable = false, precision = 12, scale = 2)
    private BigDecimal iva = BigDecimal.ZERO;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @OneToMany(mappedBy = "encabezado", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<DetalleEncabezado> detalles = new ArrayList<>();

    @Column(name = "estado", nullable = false, length = 20)
    private String estado = "PENDIENTE"; // PENDIENTE, PROCESADO, CANCELADO

    @PrePersist
    protected void onCreate() {
        if (fecha == null) {
            fecha = LocalDateTime.now();
        }
    }

    // Método para calcular totales
    public void calcularTotales() {
        this.subtotal = BigDecimal.ZERO;
        this.descuentoTotal = BigDecimal.ZERO;

        for (DetalleEncabezado detalle : detalles) {
            this.subtotal = this.subtotal.add(detalle.getValor());
            if (detalle.getDescuento() != null) {
                this.descuentoTotal = this.descuentoTotal.add(detalle.getDescuento());
            }
        }

        // Calcular IVA (19% en Colombia)
        BigDecimal subtotalConDescuento = this.subtotal.subtract(this.descuentoTotal);
        this.iva = subtotalConDescuento.multiply(new BigDecimal("0.19"));
        this.total = subtotalConDescuento.add(this.iva);
    }
}
