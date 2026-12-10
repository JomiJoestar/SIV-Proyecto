import { useState } from 'react'
import { registrarProducto } from '../services/api.js'

/**
 * Componente FormularioProducto: formulario controlado para registrar
 * productos. Usa el hook useState para manejar el estado de los campos
 * y envia los datos a la API mediante el evento onSubmit.
 */
function FormularioProducto({ onProductoRegistrado }) {
  // Estado de los campos del formulario
  const [nombre, setNombre] = useState('')
  const [descripcion, setDescripcion] = useState('')
  const [precio, setPrecio] = useState('')
  const [cantidad, setCantidad] = useState('')
  const [error, setError] = useState('')

  /**
   * Maneja el envio del formulario: registra el producto en la API.
   */
  const manejarEnvio = async (evento) => {
    evento.preventDefault()

    // Validacion: el precio y la cantidad no pueden ser negativos
    if (parseFloat(precio) < 0 || parseInt(cantidad) < 0) {
      alert('El precio y la cantidad deben ser valores positivos')
      return
    }

    const producto = { nombre, descripcion, precio: parseFloat(precio), cantidad: parseInt(cantidad) }
    setError('')
    try {
      await registrarProducto(producto)
    } catch (errorRegistro) {
      setError(errorRegistro.message)
      return
    }

    // Se limpian los campos y se refresca el listado
    setNombre('')
    setDescripcion('')
    setPrecio('')
    setCantidad('')
    if (onProductoRegistrado) onProductoRegistrado()
  }

  return (
    <form className="formulario-producto" onSubmit={manejarEnvio}>
      <h3>Registrar producto</h3>
      <label>Nombre:
        <input type="text" value={nombre} onChange={(e) => setNombre(e.target.value)} required />
      </label>
      <label>Descripción:
        <input type="text" value={descripcion} onChange={(e) => setDescripcion(e.target.value)} required />
      </label>
      <label>Precio:
        <input type="number" step="0.01" value={precio} onChange={(e) => setPrecio(e.target.value)} required />
      </label>
      <label>Cantidad:
        <input type="number" value={cantidad} onChange={(e) => setCantidad(e.target.value)} required />
      </label>
      <button type="submit">Guardar producto</button>
      {error && <p role="alert">{error}</p>}
    </form>
  )
}

export default FormularioProducto
