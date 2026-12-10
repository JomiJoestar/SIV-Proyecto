package com.siv.servlet;

import com.siv.dao.ProductoDAO;
import com.siv.modelo.Producto;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet que controla el modulo de productos de la aplicacion web.
 * Utiliza el metodo doGet para listar productos y el metodo doPost para
 * registrar productos enviados desde un formulario HTML.
 */
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();

    /**
     * Maneja las peticiones GET: listar productos o eliminar un producto
     * cuando se envia la accion "eliminar" por la URL.
     */
    @Override
    protected void doGet(HttpServletRequest peticion, HttpServletResponse respuesta)
            throws ServletException, IOException {

        String accion = peticion.getParameter("accion");

        // Si llega la accion eliminar, se elimina el producto por su id
        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(peticion.getParameter("id"));
            productoDAO.eliminar(id);
        }

        // Se consultan los productos y se envian a la vista JSP
        List<Producto> productos = productoDAO.consultarTodos();
        peticion.setAttribute("productos", productos);
        peticion.getRequestDispatcher("listar-productos.jsp").forward(peticion, respuesta);
    }

    /**
     * Maneja las peticiones POST: recibe los datos del formulario HTML
     * y registra un nuevo producto en la base de datos.
     */
    @Override
    protected void doPost(HttpServletRequest peticion, HttpServletResponse respuesta)
            throws ServletException, IOException {

        // Lectura de los parametros enviados desde el formulario
        String nombre = peticion.getParameter("nombre");
        String descripcion = peticion.getParameter("descripcion");
        double precio = Double.parseDouble(peticion.getParameter("precio"));
        int cantidad = Integer.parseInt(peticion.getParameter("cantidad"));

        // Se crea el producto y se inserta en la base de datos
        Producto producto = new Producto(0, nombre, descripcion, precio, cantidad);
        boolean insertado = productoDAO.insertar(producto);

        // Se prepara el mensaje de resultado para la vista
        String mensaje = insertado ? "Producto registrado correctamente."
                : "Error al registrar el producto.";
        peticion.setAttribute("mensaje", mensaje);

        // Se redirecciona al listado mediante el metodo GET
        respuesta.sendRedirect("productos");
    }
}
