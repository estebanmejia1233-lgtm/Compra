package com.universidad.compras.service;

import com.universidad.compras.model.*;
import com.universidad.compras.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CompraService {

    private final EncabezadoRepository encabezadoRepository;
    private final DetalleEncabezadoRepository detalleRepository;
    private final ProductoRepository productoRepository;
    private final ClienteRepository clienteRepository;

    /**
     * Crear una nueva compra (encabezado)
     */
    public Encabezado crearEncabezado(Long idCliente) {
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Encabezado encabezado = Encabezado.builder()
                .cliente(cliente)
                .fecha(LocalDateTime.now())
                .estado("PENDIENTE")
                .build();

        return encabezadoRepository.save(encabezado);
    }

    /**
     * Agregar producto a una compra
     */
    public DetalleEncabezado agregarProductoACompra(Long idEncabezado, Long idProducto, Integer cantidad, BigDecimal descuentoPorcentaje) {
        Encabezado encabezado = encabezadoRepository.findById(idEncabezado)
                .orElseThrow(() -> new RuntimeException("Encabezado no encontrado"));

        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Validar stock disponible
        if (!producto.tieneStockDisponible(cantidad)) {
            throw new RuntimeException("Stock insuficiente. Disponible: " + producto.getStock());
        }

        // Crear detalle
        DetalleEncabezado detalle = DetalleEncabezado.builder()
                .encabezado(encabezado)
                .producto(producto)
                .cantidad(cantidad)
                .valor(producto.getValorUnitario().multiply(new BigDecimal(cantidad)))
                .build();

        // Aplicar descuento si existe
        if (descuentoPorcentaje != null && descuentoPorcentaje.compareTo(BigDecimal.ZERO) > 0) {
            detalle.aplicarDescuentoPorcentaje(descuentoPorcentaje);
        }

        detalle = detalleRepository.save(detalle);

        // DESCONTAR DEL STOCK
        producto.descontarStock(cantidad);
        productoRepository.save(producto);

        log.info("Producto {} descontado del stock. Cantidad: {}, Stock restante: {}", 
                 producto.getNombre(), cantidad, producto.getStock());

        return detalle;
    }

    /**
     * Eliminar producto de una compra (RESTAURAR STOCK)
     */
    public void eliminarProductoDeCompra(Long idDetalle) {
        DetalleEncabezado detalle = detalleRepository.findById(idDetalle)
                .orElseThrow(() -> new RuntimeException("Detalle no encontrado"));

        Producto producto = detalle.getProducto();

        // AUMENTAR STOCK (revertir descuento)
        producto.aumentarStock(detalle.getCantidad());
        productoRepository.save(producto);

        // Eliminar detalle
        detalleRepository.delete(detalle);

        log.info("Producto {} restaurado al stock. Cantidad: {}, Stock actual: {}", 
                 producto.getNombre(), detalle.getCantidad(), producto.getStock());
    }

    /**
     * Calcular totales de una compra
     */
    public Encabezado calcularTotales(Long idEncabezado) {
        Encabezado encabezado = encabezadoRepository.findById(idEncabezado)
                .orElseThrow(() -> new RuntimeException("Encabezado no encontrado"));

        encabezado.calcularTotales();
        return encabezadoRepository.save(encabezado);
    }

    /**
     * Procesar/Confirmar una compra
     */
    public Encabezado procesarCompra(Long idEncabezado) {
        Encabezado encabezado = encabezadoRepository.findById(idEncabezado)
                .orElseThrow(() -> new RuntimeException("Encabezado no encontrado"));

        if (encabezado.getDetalles().isEmpty()) {
            throw new RuntimeException("No se puede procesar una compra sin detalles");
        }

        encabezado.calcularTotales();
        encabezado.setEstado("PROCESADO");

        log.info("Compra {} procesada. Total: {}", encabezado.getId(), encabezado.getTotal());

        return encabezadoRepository.save(encabezado);
    }

    /**
     * Obtener todas las compras de un cliente
     */
    @Transactional(readOnly = true)
    public List<Encabezado> obtenerComprasPorCliente(Long idCliente) {
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return encabezadoRepository.findByCliente(cliente);
    }

    /**
     * Obtener compra por ID
     */
    @Transactional(readOnly = true)
    public Encabezado obtenerCompra(Long idEncabezado) {
        return encabezadoRepository.findById(idEncabezado)
                .orElseThrow(() -> new RuntimeException("Encabezado no encontrado"));
    }

    /**
     * Cancelar una compra
     */
    public void cancelarCompra(Long idEncabezado) {
        Encabezado encabezado = encabezadoRepository.findById(idEncabezado)
                .orElseThrow(() -> new RuntimeException("Encabezado no encontrado"));

        // Restaurar stock de todos los productos
        for (DetalleEncabezado detalle : encabezado.getDetalles()) {
            Producto producto = detalle.getProducto();
            producto.aumentarStock(detalle.getCantidad());
            productoRepository.save(producto);
        }

        encabezado.setEstado("CANCELADO");
        encabezadoRepository.save(encabezado);

        log.info("Compra {} cancelada. Stock restaurado", idEncabezado);
    }

    /**
     * Obtener compras por rango de fecha
     */
    @Transactional(readOnly = true)
    public List<Encabezado> obtenerComprasPorFecha(LocalDateTime inicio, LocalDateTime fin) {
        return encabezadoRepository.findByFechaBetween(inicio, fin);
    }
}
