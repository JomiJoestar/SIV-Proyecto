package com.siv.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad JPA que representa un usuario del sistema.
 * Se mapea a la tabla usuarios de la base de datos.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    // Identificador autoincremental del usuario
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Nombre de usuario unico para el inicio de sesion
    @Column(nullable = false, unique = true, length = 50)
    private String usuario;

    // Correo electronico del usuario
    @Column(nullable = false, length = 100)
    private String correo;

    // Contrasena del usuario
    @Column(nullable = false, length = 100)
    private String contrasena;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Usuario() {
    }

    /**
     * Constructor con parametros para crear un usuario.
     */
    public Usuario(String usuario, String correo, String contrasena) {
        this.usuario = usuario;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    // Metodos getter y setter de cada atributo

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
