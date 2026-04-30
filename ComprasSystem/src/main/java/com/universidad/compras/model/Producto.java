package com.universidad.compras.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "valor_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorUnitario;

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    // Métodos para gestión de stock
    public void descontarStock(Integer cantidad) {
        if (cantidad > this.stock) {
            throw new IllegalArgumentException("Stock insuficiente. Stock disponible: " + this.stock);
        }
        this.stock -= cantidad;
    }

    public void aumentarStock(Integer cantidad) {
        this.stock += cantidad;
    }

    public boolean tieneStockDisponible(Integer cantidad) {
        return this.stock >= cantidad;
    }
}
