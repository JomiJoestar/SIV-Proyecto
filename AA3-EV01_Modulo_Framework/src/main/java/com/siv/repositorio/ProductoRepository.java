package com.siv.repositorio;

import com.siv.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA del producto. Spring Data genera automaticamente los metodos
 * basicos de acceso a datos (guardar, buscar, listar, eliminar).
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
