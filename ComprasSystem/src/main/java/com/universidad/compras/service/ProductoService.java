package com.universidad.compras.service;

import com.universidad.compras.model.Producto;
import com.universidad.compras.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Crear un nuevo producto
     */
    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Actualizar un producto
     */
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setValorUnitario(productoActualizado.getValorUnitario());
        producto.setStock(productoActualizado.getStock());

        return productoRepository.save(producto);
    }

    /**
     * Obtener todos los productos activos
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerProductosActivos() {
        return productoRepository.findByActivoTrue();
    }

    /**
     * Obtener producto por ID
     */
    @Transactional(readOnly = true)
    public Producto obtenerProducto(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    /**
     * Obtener productos con stock disponible
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerProductosConStock() {
        return productoRepository.findByStockGreaterThan(0);
    }

    /**
     * Eliminar un producto
     */
    public void eliminarProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setActivo(false);
        productoRepository.save(producto);
    }

    /**
     * Obtener todos los productos
     */
    @Transactional(readOnly = true)
    public List<Producto> obtenerTodosProductos() {
        return productoRepository.findAll();
    }
}
