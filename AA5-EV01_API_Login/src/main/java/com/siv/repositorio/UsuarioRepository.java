package com.siv.repositorio;

import com.siv.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA del usuario. Incluye la consulta de un usuario por su
 * nombre de usuario, necesaria para validar el inicio de sesion.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    /**
     * Busca un usuario por su nombre de usuario.
     *
     * @param usuario nombre de usuario
     * @return usuario encontrado o null si no existe
     */
    Usuario findByUsuario(String usuario);
}
