package com.siv.repositorio;

import com.siv.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA del usuario. Incluye la consulta por nombre de usuario
 * para validar el inicio de sesion.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    /**
     * Busca un usuario por su nombre de usuario.
     */
    Usuario findByUsuario(String usuario);
}
