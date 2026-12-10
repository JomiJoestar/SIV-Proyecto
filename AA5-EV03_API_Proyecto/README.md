# API del Proyecto SIV (Servicios Web)
## Evidencia GA7-220501096-AA5-EV03 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
API del **Sistema de Inventario y Ventas (SIV)** desarrollada con Spring Boot.
Contiene los servicios web necesarios para cumplir con las características del software:
gestión de productos, clientes, ventas y usuarios (registro e inicio de sesión).

## Estructura del proyecto
```
src/main/java/com/siv/
├── ApiSivApplication.java            (clase principal)
├── modelo/                           (entidades JPA)
│   ├── Producto.java
│   ├── Cliente.java
│   ├── Venta.java
│   └── Usuario.java
├── repositorio/                      (interfaces JPA)
└── controlador/                      (servicios web REST)
    ├── ProductoController.java
    ├── ClienteController.java
    ├── VentaController.java
    └── UsuarioController.java
```

## Requisitos
- JDK 17, Maven, MySQL 8 (base de datos `bd_inventario`)

## Pasos para ejecutar
1. `mvn spring-boot:run` (la API inicia en el puerto 8080)
2. Probar los endpoints con Postman (evidencia AA5-EV04).

## Documentación de los servicios

### Módulo de productos
| Método | URL | Descripción |
|---|---|---|
| GET | /api/productos | Listar productos |
| GET | /api/productos/{id} | Consultar producto por id |
| POST | /api/productos | Registrar producto |
| PUT | /api/productos/{id} | Actualizar producto |
| DELETE | /api/productos/{id} | Eliminar producto |

### Módulo de clientes
| Método | URL | Descripción |
|---|---|---|
| GET | /api/clientes | Listar clientes |
| GET | /api/clientes/{id} | Consultar cliente por id |
| POST | /api/clientes | Registrar cliente |
| PUT | /api/clientes/{id} | Actualizar cliente |
| DELETE | /api/clientes/{id} | Eliminar cliente |

### Módulo de ventas
| Método | URL | Descripción |
|---|---|---|
| GET | /api/ventas | Listar ventas |
| GET | /api/ventas/{id} | Consultar venta por id |
| POST | /api/ventas | Registrar venta (calcula total y descuenta inventario) |

### Módulo de usuarios
| Método | URL | Descripción |
|---|---|---|
| POST | /api/usuarios/registro | Registrar usuario |
| POST | /api/usuarios/login | Iniciar sesión |

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA5-EV03_API_Proyecto

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA5_EV03.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
