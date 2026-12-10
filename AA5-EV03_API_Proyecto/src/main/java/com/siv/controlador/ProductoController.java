package com.siv.controlador;

import com.siv.modelo.Producto;
import com.siv.repositorio.ProductoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web (API) del modulo de productos del proyecto SIV.
 * Expone los endpoints CRUD de productos.
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    // Repositorio inyectado automaticamente por Spring
    private final ProductoRepository productoRepository;

    /**
     * Constructor con inyeccion de dependencias.
     */
    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Servicio: listar todos los productos.
     * URL: GET /api/productos
     */
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    /**
     * Servicio: consultar un producto por su id.
     * URL: GET /api/productos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> consultarProducto(@PathVariable int id) {
        Optional<Producto> producto = productoRepository.findById(id);
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Servicio: registrar un nuevo producto.
     * URL: POST /api/productos
     */
    @PostMapping
    public ResponseEntity<Producto> insertarProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoRepository.save(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    /**
     * Servicio: actualizar un producto existente.
     * URL: PUT /api/productos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable int id,
                                                       @RequestBody Producto productoActualizado) {
        // Se valida que el producto exista antes de actualizar
        Optional<Producto> productoExistente = productoRepository.findById(id);
        if (productoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Producto producto = productoExistente.get();
        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setCantidad(productoActualizado.getCantidad());
        return ResponseEntity.ok(productoRepository.save(producto));
    }

    /**
     * Servicio: eliminar un producto por su id.
     * URL: DELETE /api/productos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable int id) {
        // Se valida que el producto exista antes de eliminar
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
