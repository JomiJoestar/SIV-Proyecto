package com.siv.controlador;

import com.siv.modelo.Producto;
import com.siv.servicio.ProductoService;
import jakarta.validation.Valid;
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
 * Controlador REST del modulo de productos.
 * Expone los endpoints CRUD del sistema SIV.
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    // Servicio inyectado automaticamente por Spring
    private final ProductoService productoService;

    /**
     * Constructor con inyeccion de dependencias del servicio.
     */
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /**
     * Endpoint GET: lista todos los productos.
     * URL: GET /api/productos
     */
    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.consultarTodos();
    }

    /**
     * Endpoint GET: consulta un producto por su id.
     * URL: GET /api/productos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> consultarProducto(@PathVariable int id) {
        Optional<Producto> producto = productoService.consultarPorId(id);
        return producto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint POST: registra un nuevo producto.
     * URL: POST /api/productos
     */
    @PostMapping
    public ResponseEntity<Producto> insertarProducto(@Valid @RequestBody Producto producto) {
        Producto nuevoProducto = productoService.insertar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    /**
     * Endpoint PUT: actualiza un producto existente.
     * URL: PUT /api/productos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable int id,
                                                       @Valid @RequestBody Producto producto) {
        Optional<Producto> productoActualizado = productoService.actualizar(id, producto);
        return productoActualizado.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint DELETE: elimina un producto por su id.
     * URL: DELETE /api/productos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable int id) {
        boolean eliminado = productoService.eliminar(id);
        return eliminado ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
