# Módulo Web con Spring Boot (Framework)
## Evidencia GA7-220501096-AA3-EV01 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
Módulo del proyecto **Sistema de Inventario y Ventas (SIV)** desarrollado con el framework
**Spring Boot 3** (framework de Java para desarrollo ágil). Implementa el CRUD de productos
con arquitectura en capas: controlador REST, servicio, repositorio JPA y entidad.

## Estructura del proyecto
```
src/main/java/com/siv/
├── SivApplication.java               (clase principal)
├── modelo/Producto.java              (entidad JPA)
├── repositorio/ProductoRepository.java
├── servicio/ProductoService.java     (lógica de negocio)
└── controlador/ProductoController.java (API REST)
src/main/resources/
├── application.properties            (configuración BD y servidor)
└── static/index.html                 (página de prueba del API)
```

## Requisitos
- JDK 17, Maven, MySQL 8 (base de datos `bd_inventario`)

## Pasos para ejecutar
1. `mvn spring-boot:run`
2. Abrir http://localhost:8080 (página de prueba)
3. API REST disponible en http://localhost:8080/api/productos

## Endpoints del módulo
| Método | URL | Descripción |
|---|---|---|
| GET | /api/productos | Listar productos |
| GET | /api/productos/{id} | Consultar por id |
| POST | /api/productos | Registrar producto |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto |

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA3-EV01_Modulo_Framework

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA3_EV01.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
