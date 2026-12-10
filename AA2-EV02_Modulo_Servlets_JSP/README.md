# Módulo Web de Productos con Servlets y JSP
## Evidencia GA7-220501096-AA2-EV02 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
Proyecto web Java (Maven WAR) del módulo de productos del **Sistema de Inventario y Ventas (SIV)**,
desarrollado con **Servlets y JSP**. Contiene formularios HTML con servlets, uso de los métodos
**GET y POST** y elementos de **JSP** (directivas, scriptlets y expresiones).

## Estructura del proyecto
```
src/main/java/com/siv/
├── modelo/Producto.java       (clase modelo)
├── dao/ConexionBD.java        (conexión JDBC)
├── dao/ProductoDAO.java       (operaciones CRUD)
└── servlet/ProductoServlet.java (doGet: listar/eliminar - doPost: registrar)
src/main/webapp/
├── WEB-INF/web.xml            (configuración del servlet)
├── index.jsp                  (página de inicio)
├── formulario-producto.jsp    (formulario HTML con método POST)
└── listar-productos.jsp       (listado con elementos JSP)
```

## Requisitos
- JDK 17
- Maven
- Apache Tomcat 9
- MySQL 8 con la base de datos `bd_inventario` (ejecutar el script incluido en `sql/base_datos.sql`)

La conexión toma `SIV_DB_URL`, `SIV_DB_USUARIO` y `SIV_DB_CONTRASENA` del entorno de Tomcat si están definidas.

## Pasos para ejecutar
1. Compilar y empaquetar: `mvn package` (genera `siv-productos-web.war`)
2. Copiar el WAR a la carpeta `webapps` de Tomcat (o usar NetBeans con Tomcat configurado).
3. Abrir el navegador en: `http://localhost:8080/siv-productos-web/`

## Funcionalidades
- **GET `/productos`:** lista los productos y permite eliminarlos.
- **POST `/productos`:** registra productos enviados desde el formulario HTML.

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA2-EV02_Modulo_Servlets_JSP

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA2_EV02.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
