# Componente Front-end del Proyecto (React + Vite)
## Evidencia GA7-220501096-AA4-EV03 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
Front-end del **Sistema de Inventario y Ventas (SIV)** desarrollado con **React JS** y la
herramienta de construcción **Vite**. Implementa los componentes definidos en la evidencia
AA4-EV02 (Navbar, FormularioProducto, ListaProductos, Footer) y se conecta con la API
desarrollada en Spring Boot.

## Requisitos
- Node.js 18 o superior
- Backend Spring Boot ejecutándose en http://localhost:8080 (evidencia AA3-EV01)

## Pasos para ejecutar
1. Instalar las dependencias fijadas en el archivo de bloqueo con `npm ci`.
2. Ejecutar en modo desarrollo: `npm run dev`
3. Abrir http://localhost:5173

Para compilar, usa `npm run build`. Vite redirige `/api` al backend durante el desarrollo y la vista previa. Se puede configurar otro origen con `SIV_API_ORIGEN`. Si se publica `dist/` en un servidor web, ese servidor debe redirigir `/api` al backend.

## Estructura del proyecto
```
src/
├── main.jsx                      (punto de entrada)
├── App.jsx                       (componente raíz)
├── styles.css                    (estilos de la aplicación)
├── components/
│   ├── Navbar.jsx
│   ├── FormularioProducto.jsx
│   ├── ListaProductos.jsx
│   └── Footer.jsx
└── services/
    └── api.js                    (conexión con el backend)
```

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA4-EV03_Frontend_React

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA4_EV03.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
