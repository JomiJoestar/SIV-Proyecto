import { useState } from 'react'
import Navbar from './components/Navbar.jsx'
import FormularioProducto from './components/FormularioProducto.jsx'
import ListaProductos from './components/ListaProductos.jsx'
import Footer from './components/Footer.jsx'

/**
 * Componente raiz de la aplicacion SIV.
 * Compone la interfaz con los componentes Navbar, FormularioProducto,
 * ListaProductos y Footer.
 */
function App() {
  const [versionListado, setVersionListado] = useState(0)

  return (
    <div className="app">
      <Navbar />
      <main className="contenido">
        <h2>Gestión de productos</h2>
        <FormularioProducto onProductoRegistrado={() => setVersionListado(version => version + 1)} />
        <ListaProductos actualizar={versionListado} />
      </main>
      <Footer />
    </div>
  )
}

export default App
