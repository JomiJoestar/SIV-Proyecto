package com.siv.servicio;

import com.siv.modelo.Producto;
import com.siv.repositorio.ProductoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Servicio con la logica de negocio del modulo de productos.
 * Implementa las operaciones CRUD usando el repositorio JPA.
 */
@Service
public class ProductoService {

    // Repositorio inyectado automaticamente por Spring
    private final ProductoRepository productoRepository;

    /**
     * Constructor con inyeccion de dependencias del repositorio.
     */
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Registra un nuevo producto en la base de datos.
     */
    public Producto insertar(Producto producto) {
        return productoRepository.save(producto);
    }

    /**
     * Consulta todos los productos registrados.
     */
    public List<Producto> consultarTodos() {
        return productoRepository.findAll();
    }

    /**
     * Consulta un producto por su identificador.
     */
    public Optional<Producto> consultarPorId(int id) {
        return productoRepository.findById(id);
    }

    /**
     * Actualiza los datos de un producto existente.
     */
    public Optional<Producto> actualizar(int id, Producto productoActualizado) {
        // Se busca el producto; si existe, se actualizan sus datos
        return productoRepository.findById(id).map(producto -> {
            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setCantidad(productoActualizado.getCantidad());
            return productoRepository.save(producto);
        });
    }

    /**
     * Elimina un producto por su identificador.
     *
     * @return true si el producto fue eliminado, false si no existe
     */
    public boolean eliminar(int id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
