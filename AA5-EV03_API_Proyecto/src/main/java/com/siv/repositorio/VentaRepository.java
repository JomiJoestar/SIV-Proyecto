package com.siv.repositorio;

import com.siv.modelo.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA de la venta con los metodos basicos de acceso a datos.
 */
@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {
}
