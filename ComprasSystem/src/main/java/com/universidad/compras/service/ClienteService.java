package com.universidad.compras.service;

import com.universidad.compras.model.Cliente;
import com.universidad.compras.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;

    /**
     * Crear un nuevo cliente
     */
    public Cliente crearCliente(Cliente cliente) {
        if (clienteRepository.findByCorreo(cliente.getCorreo()).isPresent()) {
            throw new RuntimeException("El correo ya está registrado");
        }
        return clienteRepository.save(cliente);
    }

    /**
     * Actualizar un cliente
     */
    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellido(clienteActualizado.getApellido());
        cliente.setCorreo(clienteActualizado.getCorreo());

        return clienteRepository.save(cliente);
    }

    /**
     * Obtener cliente por ID
     */
    @Transactional(readOnly = true)
    public Cliente obtenerCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    /**
     * Obtener cliente por correo
     */
    @Transactional(readOnly = true)
    public Cliente obtenerClientePorCorreo(String correo) {
        return clienteRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    /**
     * Obtener todos los clientes
     */
    @Transactional(readOnly = true)
    public List<Cliente> obtenerTodosClientes() {
        return clienteRepository.findAll();
    }

    /**
     * Eliminar un cliente (lógico)
     */
    public void eliminarCliente(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setActivo(false);
        clienteRepository.save(cliente);
    }
}
