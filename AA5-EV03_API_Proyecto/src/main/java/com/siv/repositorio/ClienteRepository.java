package com.siv.repositorio;

import com.siv.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA del cliente con los metodos basicos de acceso a datos.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
