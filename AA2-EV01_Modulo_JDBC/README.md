# Módulo de Productos con JDBC
## Evidencia GA7-220501096-AA2-EV01 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
Proyecto Java (Maven) del módulo de gestión de productos del **Sistema de Inventario y Ventas (SIV)**,
con conexión a la base de datos MySQL mediante **JDBC** e implementación de las funcionalidades de
**inserción, consulta, actualización y eliminación (CRUD)**.

## Estructura del proyecto
```
src/main/java/com/siv/
├── modelo/Producto.java       (clase modelo)
├── dao/ConexionBD.java        (conexión JDBC a MySQL)
├── dao/ProductoDAO.java       (operaciones CRUD)
└── vista/Main.java            (menú de consola)
sql/base_datos.sql             (script de base de datos)
```

## Requisitos
- JDK 17
- Maven
- MySQL 8. Se puede configurar la conexión con `SIV_DB_URL`, `SIV_DB_USUARIO` y `SIV_DB_CONTRASENA`.

## Pasos para ejecutar
1. Ejecutar el script `sql/base_datos.sql` en MySQL (crea `bd_inventario` y la tabla `productos`).
2. Compilar: `mvn compile`
3. Ejecutar: `mvn exec:java -Dexec.mainClass="com.siv.vista.Main"`
   (o desde NetBeans/IntelliJ: clic derecho en `Main.java` → Run)

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA2-EV01_Modulo_JDBC

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA2_EV01.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
