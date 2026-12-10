# API de Registro e Inicio de Sesión (Servicio Web - Caso)
## Evidencia GA7-220501096-AA5-EV01 - Aprendiz: Yomaira Pardo - Ficha: 3336198

## Descripción
Servicio web REST desarrollado con Spring Boot que permite el **registro** y el **inicio de
sesión** de usuarios del SIV. El servicio recibe un usuario y una contraseña; si la
autenticación es correcta devuelve un mensaje de autenticación satisfactoria y, en caso
contrario, devuelve error en la autenticación.

## Estructura del proyecto
```
src/main/java/com/siv/
├── ApiLoginApplication.java      (clase principal)
├── modelo/Usuario.java           (entidad JPA)
├── repositorio/UsuarioRepository.java
├── servicio/UsuarioService.java  (registro y autenticación)
└── controlador/UsuarioController.java (endpoints REST)
```

## Requisitos
- JDK 17, Maven, MySQL 8 (base de datos `bd_inventario`)

## Pasos para ejecutar
1. `mvn spring-boot:run` (la API inicia en el puerto 8081)
2. Probar los endpoints con Postman (evidencia AA5-EV02).

## Endpoints
| Método | URL | Descripción |
|---|---|---|
| POST | /api/usuarios/registro | Registra un nuevo usuario (usuario, correo, contraseña) |
| POST | /api/usuarios/login | Inicia sesión (usuario, contraseña) |

### Ejemplo de cuerpo JSON (registro)
```json
{
  "usuario": "yomaira",
  "correo": "yomaira@ejemplo.com",
  "contrasena": "123456"
}
```

### Ejemplo de cuerpo JSON (login)
```json
{
  "usuario": "yomaira",
  "contrasena": "123456"
}
```

## Código en GitHub

https://github.com/JomiJoestar/SIV-Proyecto/tree/main/AA5-EV01_API_Login

## Entrega
- Comprimir la carpeta del proyecto como: `YomairaPardo_AA5_EV01.zip`
- Incluir el archivo `ENLACE_REPOSITORIO.txt` con la URL del repositorio.
