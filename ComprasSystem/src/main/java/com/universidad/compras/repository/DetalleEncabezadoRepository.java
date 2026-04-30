package com.universidad.compras.repository;

import com.universidad.compras.model.DetalleEncabezado;
import com.universidad.compras.model.Encabezado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleEncabezadoRepository extends JpaRepository<DetalleEncabezado, Long> {
    List<DetalleEncabezado> findByEncabezado(Encabezado encabezado);
}
