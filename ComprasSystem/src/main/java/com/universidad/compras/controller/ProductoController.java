package com.universidad.compras.controller;

import com.universidad.compras.dto.ProductoDTO;
import com.universidad.compras.model.Producto;
import com.universidad.compras.service.ProductoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ProductoController {

    private final ProductoService productoService;

    /**
     * Obtener todos los productos
     */
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> obtenerTodos() {
        List<ProductoDTO> productos = productoService.obtenerTodosProductos()
                .stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    /**
     * Obtener productos activos
     */
    @GetMapping("/activos")
    public ResponseEntity<List<ProductoDTO>> obtenerActivos() {
        List<ProductoDTO> productos = productoService.obtenerProductosActivos()
                .stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    /**
     * Obtener productos con stock
     */
    @GetMapping("/con-stock")
    public ResponseEntity<List<ProductoDTO>> obtenerConStock() {
        List<ProductoDTO> productos = productoService.obtenerProductosConStock()
                .stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }

    /**
     * Obtener producto por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Producto producto = productoService.obtenerProducto(id);
            return ResponseEntity.ok(mapearADTO(producto));
        } catch (Exception e) {
            log.error("Error al obtener producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Crear un nuevo producto
     */
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ProductoDTO productoDTO) {
        try {
            Producto producto = Producto.builder()
                    .nombre(productoDTO.getNombre())
                    .descripcion(productoDTO.getDescripcion())
                    .valorUnitario(productoDTO.getValorUnitario())
                    .stock(productoDTO.getStock())
                    .build();

            Producto productoCreado = productoService.crearProducto(producto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(mapearADTO(productoCreado));
        } catch (Exception e) {
            log.error("Error al crear producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Actualizar un producto
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody ProductoDTO productoDTO) {
        try {
            Producto productoActualizado = Producto.builder()
                    .nombre(productoDTO.getNombre())
                    .descripcion(productoDTO.getDescripcion())
                    .valorUnitario(productoDTO.getValorUnitario())
                    .stock(productoDTO.getStock())
                    .build();

            Producto actualizado = productoService.actualizarProducto(id, productoActualizado);
            return ResponseEntity.ok(mapearADTO(actualizado));
        } catch (Exception e) {
            log.error("Error al actualizar producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Eliminar un producto
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            productoService.eliminarProducto(id);
            return ResponseEntity.ok("Producto eliminado exitosamente");
        } catch (Exception e) {
            log.error("Error al eliminar producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Mapear Producto a ProductoDTO
     */
    private ProductoDTO mapearADTO(Producto producto) {
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .valorUnitario(producto.getValorUnitario())
                .stock(producto.getStock())
                .activo(producto.getActivo())
                .build();
    }
}
