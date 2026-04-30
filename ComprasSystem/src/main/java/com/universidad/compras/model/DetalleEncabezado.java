package com.universidad.compras.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_encabezado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleEncabezado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_encabezado", nullable = false)
    private Encabezado encabezado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal valor; // Subtotal del detalle (cantidad * valor unitario)

    @Column(name = "descuento", precision = 12, scale = 2)
    private BigDecimal descuento = BigDecimal.ZERO; // Descuento por item

    @PostLoad
    @PostPersist
    protected void calcularValor() {
        if (producto != null && cantidad != null) {
            this.valor = producto.getValorUnitario().multiply(new BigDecimal(cantidad));
        }
    }

    // Método para aplicar descuento porcentual
    public void aplicarDescuentoPorcentaje(BigDecimal porcentaje) {
        if (this.valor != null) {
            this.descuento = this.valor.multiply(porcentaje).divide(new BigDecimal(100));
        }
    }

    // Método para aplicar descuento fijo
    public void aplicarDescuentoFijo(BigDecimal monto) {
        this.descuento = monto;
    }
}
