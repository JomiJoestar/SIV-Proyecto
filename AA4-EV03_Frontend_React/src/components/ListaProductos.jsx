import { useState, useEffect } from 'react'
import { consultarProductos, eliminarProducto } from '../services/api.js'

/**
 * Componente ListaProductos: tabla que muestra los productos registrados.
 * Usa el hook useEffect para cargar los productos desde la API al montar
 * el componente y permite eliminarlos con el evento onClick.
 */
function ListaProductos({ actualizar }) {
  // Estado de la lista de productos
  const [productos, setProductos] = useState([])

  /**
   * Carga los productos desde la API.
   */
  const cargarProductos = async () => {
    const datos = await consultarProductos()
    setProductos(datos)
  }

  // Efecto que se ejecuta al montar el componente y cuando cambia 'actualizar'
  useEffect(() => {
    cargarProductos()
  }, [actualizar])

  /**
   * Elimina un producto por su id.
   */
  const manejarEliminar = async (id) => {
    await eliminarProducto(id)
    cargarProductos()
  }

  return (
    <table className="tabla-productos">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nombre</th>
          <th>Descripción</th>
          <th>Precio</th>
          <th>Cantidad</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        {productos.map((producto) => (
          <tr key={producto.id}>
            <td>{producto.id}</td>
            <td>{producto.nombre}</td>
            <td>{producto.descripcion}</td>
            <td>${producto.precio}</td>
            <td>{producto.cantidad}</td>
            <td>
              <button onClick={() => manejarEliminar(producto.id)}>Eliminar</button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}

export default ListaProductos
