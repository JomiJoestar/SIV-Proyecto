// URL base del backend (API desarrollada en Spring Boot)
const URL_BASE = '/api'

/**
 * Consulta todos los productos (GET /api/productos).
 */
export async function consultarProductos() {
  const respuesta = await fetch(`${URL_BASE}/productos`)
  return respuesta.json()
}

/**
 * Registra un nuevo producto (POST /api/productos).
 */
export async function registrarProducto(producto) {
  const respuesta = await fetch(`${URL_BASE}/productos`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(producto)
  })
  if (!respuesta.ok) throw new Error('No se pudo registrar el producto.')
  return respuesta.json()
}

/**
 * Elimina un producto por su id (DELETE /api/productos/{id}).
 */
export async function eliminarProducto(id) {
  await fetch(`${URL_BASE}/productos/${id}`, { method: 'DELETE' })
}
