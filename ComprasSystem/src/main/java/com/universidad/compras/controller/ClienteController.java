package com.universidad.compras.controller;

import com.universidad.compras.dto.ClienteDTO;
import com.universidad.compras.model.Cliente;
import com.universidad.compras.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * Obtener todos los clientes
     */
    @GetMapping
    public ResponseEntity<List<ClienteDTO>> obtenerTodos() {
        List<ClienteDTO> clientes = clienteService.obtenerTodosClientes()
                .stream()
                .map(this::mapearADTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clientes);
    }

    /**
     * Obtener cliente por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Cliente cliente = clienteService.obtenerCliente(id);
            return ResponseEntity.ok(mapearADTO(cliente));
        } catch (Exception e) {
            log.error("Error al obtener cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Obtener cliente por correo
     */
    @GetMapping("/correo/{correo}")
    public ResponseEntity<?> obtenerPorCorreo(@PathVariable String correo) {
        try {
            Cliente cliente = clienteService.obtenerClientePorCorreo(correo);
            return ResponseEntity.ok(mapearADTO(cliente));
        } catch (Exception e) {
            log.error("Error al obtener cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Crear un nuevo cliente
     */
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ClienteDTO clienteDTO) {
        try {
            Cliente cliente = Cliente.builder()
                    .nombre(clienteDTO.getNombre())
                    .apellido(clienteDTO.getApellido())
                    .correo(clienteDTO.getCorreo())
                    .fecha(LocalDateTime.now())
                    .activo(true)
                    .build();

            Cliente clienteCreado = clienteService.crearCliente(cliente);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(mapearADTO(clienteCreado));
        } catch (Exception e) {
            log.error("Error al crear cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Actualizar un cliente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        try {
            Cliente clienteActualizado = Cliente.builder()
                    .nombre(clienteDTO.getNombre())
                    .apellido(clienteDTO.getApellido())
                    .correo(clienteDTO.getCorreo())
                    .build();

            Cliente actualizado = clienteService.actualizarCliente(id, clienteActualizado);
            return ResponseEntity.ok(mapearADTO(actualizado));
        } catch (Exception e) {
            log.error("Error al actualizar cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Eliminar un cliente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            clienteService.eliminarCliente(id);
            return ResponseEntity.ok("Cliente eliminado exitosamente");
        } catch (Exception e) {
            log.error("Error al eliminar cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Mapear Cliente a ClienteDTO
     */
    private ClienteDTO mapearADTO(Cliente cliente) {
        return ClienteDTO.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .correo(cliente.getCorreo())
                .fecha(cliente.getFecha())
                .activo(cliente.getActivo())
                .build();
    }
}
