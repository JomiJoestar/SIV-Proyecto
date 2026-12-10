package com.siv.repositorio;

import com.siv.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA del producto con los metodos basicos de acceso a datos.
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
