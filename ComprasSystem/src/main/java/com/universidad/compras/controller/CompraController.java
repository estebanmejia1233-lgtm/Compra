package com.universidad.compras.controller;

import com.universidad.compras.dto.CompraRequestDTO;
import com.universidad.compras.dto.CompraResponseDTO;
import com.universidad.compras.model.Encabezado;
import com.universidad.compras.service.CompraService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/compras")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class CompraController {

    private final CompraService compraService;

    /**
     * Crear una nueva compra (encabezado)
     */
    @PostMapping("/crear")
    public ResponseEntity<?> crearCompra(@RequestParam Long idCliente) {
        try {
            Encabezado encabezado = compraService.crearEncabezado(idCliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                mapearEncabezadoAResponse(encabezado)
            );
        } catch (Exception e) {
            log.error("Error al crear compra: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Agregar producto a una compra
     */
    @PostMapping("/{idEncabezado}/agregar-producto")
    public ResponseEntity<?> agregarProducto(
            @PathVariable Long idEncabezado,
            @RequestParam Long idProducto,
            @RequestParam Integer cantidad,
            @RequestParam(required = false) BigDecimal descuentoPorcentaje) {
        try {
            compraService.agregarProductoACompra(idEncabezado, idProducto, cantidad, descuentoPorcentaje);
            Encabezado encabezado = compraService.obtenerCompra(idEncabezado);
            return ResponseEntity.ok(mapearEncabezadoAResponse(encabezado));
        } catch (Exception e) {
            log.error("Error al agregar producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Eliminar producto de una compra
     */
    @DeleteMapping("/{idEncabezado}/producto/{idDetalle}")
    public ResponseEntity<?> eliminarProducto(
            @PathVariable Long idEncabezado,
            @PathVariable Long idDetalle) {
        try {
            compraService.eliminarProductoDeCompra(idDetalle);
            Encabezado encabezado = compraService.obtenerCompra(idEncabezado);
            return ResponseEntity.ok(mapearEncabezadoAResponse(encabezado));
        } catch (Exception e) {
            log.error("Error al eliminar producto: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Procesar una compra
     */
    @PostMapping("/{idEncabezado}/procesar")
    public ResponseEntity<?> procesarCompra(@PathVariable Long idEncabezado) {
        try {
            Encabezado encabezado = compraService.procesarCompra(idEncabezado);
            return ResponseEntity.ok(mapearEncabezadoAResponse(encabezado));
        } catch (Exception e) {
            log.error("Error al procesar compra: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Obtener compra por ID
     */
    @GetMapping("/{idEncabezado}")
    public ResponseEntity<?> obtenerCompra(@PathVariable Long idEncabezado) {
        try {
            Encabezado encabezado = compraService.obtenerCompra(idEncabezado);
            return ResponseEntity.ok(mapearEncabezadoAResponse(encabezado));
        } catch (Exception e) {
            log.error("Error al obtener compra: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Obtener compras de un cliente
     */
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<?> obtenerComprasPorCliente(@PathVariable Long idCliente) {
        try {
            List<Encabezado> compras = compraService.obtenerComprasPorCliente(idCliente);
            List<CompraResponseDTO> respuestas = compras.stream()
                    .map(this::mapearEncabezadoAResponse)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(respuestas);
        } catch (Exception e) {
            log.error("Error al obtener compras: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Cancelar una compra
     */
    @PostMapping("/{idEncabezado}/cancelar")
    public ResponseEntity<?> cancelarCompra(@PathVariable Long idEncabezado) {
        try {
            compraService.cancelarCompra(idEncabezado);
            return ResponseEntity.ok("Compra cancelada exitosamente");
        } catch (Exception e) {
            log.error("Error al cancelar compra: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Obtener compras por rango de fechas
     */
    @GetMapping("/por-fecha")
    public ResponseEntity<?> obtenerComprasPorFecha(
            @RequestParam String inicio,
            @RequestParam String fin) {
        try {
            LocalDateTime fechaInicio = LocalDateTime.parse(inicio);
            LocalDateTime fechaFin = LocalDateTime.parse(fin);
            List<Encabezado> compras = compraService.obtenerComprasPorFecha(fechaInicio, fechaFin);
            List<CompraResponseDTO> respuestas = compras.stream()
                    .map(this::mapearEncabezadoAResponse)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(respuestas);
        } catch (Exception e) {
            log.error("Error al obtener compras por fecha: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Mapear Encabezado a CompraResponseDTO
     */
    private CompraResponseDTO mapearEncabezadoAResponse(Encabezado encabezado) {
        List<CompraResponseDTO.DetalleCompraDTO> detalles = encabezado.getDetalles().stream()
                .map(d -> CompraResponseDTO.DetalleCompraDTO.builder()
                        .id(d.getId())
                        .idProducto(d.getProducto().getId())
                        .producto(d.getProducto().getNombre())
                        .cantidad(d.getCantidad())
                        .valorUnitario(d.getProducto().getValorUnitario())
                        .valor(d.getValor())
                        .descuento(d.getDescuento())
                        .build())
                .collect(Collectors.toList());

        return CompraResponseDTO.builder()
                .id(encabezado.getId())
                .idCliente(encabezado.getCliente().getId())
                .cliente(encabezado.getCliente().getNombre() + " " + encabezado.getCliente().getApellido())
                .fecha(encabezado.getFecha())
                .subtotal(encabezado.getSubtotal())
                .descuentoTotal(encabezado.getDescuentoTotal())
                .iva(encabezado.getIva())
                .total(encabezado.getTotal())
                .estado(encabezado.getEstado())
                .detalles(detalles)
                .build();
    }
}
