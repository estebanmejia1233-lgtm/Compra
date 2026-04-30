package com.universidad.compras.repository;

import com.universidad.compras.model.Encabezado;
import com.universidad.compras.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EncabezadoRepository extends JpaRepository<Encabezado, Long> {
    List<Encabezado> findByCliente(Cliente cliente);
    List<Encabezado> findByEstado(String estado);
    List<Encabezado> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
    List<Encabezado> findByClienteAndEstado(Cliente cliente, String estado);
}
