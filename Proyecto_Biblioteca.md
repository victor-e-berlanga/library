# Proyecto práctico — Sistema de préstamos de libros

## 1. Objetivo

Desarrollar una API REST que permita registrar, consultar y devolver préstamos de libros, aplicando arquitectura por capas, reglas de negocio, validaciones, persistencia y pruebas automatizadas.

Usa el proyecto `02-api` del taller como referencia mientras desarrollas tu propia aplicación.

## 2. Tecnologías

- Java 21.
- Spring Boot.
- Maven.
- Spring JDBC (`JdbcTemplate`).
- H2 como base de datos.
- JUnit para pruebas automatizadas.
- Postman para probar la API.
- VS Code para escribir y depurar el código.

## 3. Organización del proyecto

```text
biblioteca/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/biblioteca/
    │   │   ├── Aplicacion.java
    │   │   ├── controller/
    │   │   │   └── PrestamoController.java
    │   │   ├── service/
    │   │   │   └── PrestamoService.java
    │   │   ├── repository/
    │   │   │   ├── PrestamoRepository.java
    │   │   │   └── PrestamoJdbcRepository.java
    │   │   ├── model/
    │   │   │   ├── Prestamo.java
    │   │   │   └── Estado.java
    │   │   ├── domain/
    │   │   │   └── ReglasPrestamo.java
    │   │   ├── dto/
    │   │   │   └── CrearPrestamoRequest.java
    │   │   └── exception/
    │   │       ├── PrestamoNoEncontradoException.java
    │   │       └── GlobalExceptionHandler.java
    │   └── resources/
    │       ├── application.yml
    │       └── schema.sql
    └── test/java/com/biblioteca/
        ├── domain/
        ├── service/
        └── controller/
```

### Responsabilidad de cada capa

| Paquete | Responsabilidad |
|---|---|
| `controller` | Recibir peticiones REST y construir respuestas HTTP. |
| `service` | Coordinar la creación, consulta y devolución de préstamos. |
| `repository` | Ejecutar las consultas SQL y acceder a la base de datos. |
| `model` | Representar los préstamos y sus estados. |
| `domain` | Definir las reglas de negocio reutilizables. |
| `dto` | Definir la estructura de los datos recibidos por la API. |
| `exception` | Gestionar y convertir los errores en respuestas apropiadas. |

El controlador llama al servicio. El servicio aplica las reglas del dominio y utiliza el repositorio para acceder a los datos.

```mermaid
flowchart TD
    A[Cliente HTTP] --> B[Controller]
    B --> C[Service]
    C --> D[Domain y Model]
    C --> E[Repository]
    E --> F[(Base de datos)]
```

## 4. Modelo de datos

### Prestamo

| Atributo | Tipo |
|---|---|
| `id` | Long |
| `libro` | String |
| `persona` | String |
| `estado` | Estado |

### Estado

Crea un enum con dos valores posibles.

- `ACTIVO`
- `DEVUELTO`

El servidor genera el ID y establece el estado inicial del préstamo.

## 5. Endpoints requeridos

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/prestamos` | Registrar un préstamo. |
| GET | `/prestamos` | Listar los préstamos. |
| GET | `/prestamos/{id}` | Consultar un préstamo. |
| PUT | `/prestamos/{id}/devolucion` | Registrar la devolución de un libro. |
| GET | `/prestamos?estado=ACTIVO&page=0&size=10` | Filtrar y paginar los préstamos. |

### Ejemplo de creación

Petición `POST /prestamos` con `Content-Type: application/json`.

```json
{
    "libro": "El principito",
    "persona": "Victor"
}
```

Respuesta `201 Created`.

```json
{
    "id": 1,
    "libro": "El principito",
    "persona": "Victor",
    "estado": "ACTIVO"
}
```

Incluye en la respuesta el encabezado `Location` con la ruta del préstamo recién creado, por ejemplo, `/prestamos/1`.

## 6. Reglas de negocio y validaciones

- [ ] El nombre del libro es obligatorio y admite hasta 100 caracteres.
- [ ] El nombre de la persona es obligatorio y admite hasta 80 caracteres.
- [ ] Se eliminan los espacios al principio y al final de los nombres.
- [ ] Todo préstamo nuevo comienza en estado `ACTIVO`.
- [ ] Una devolución cambia el estado a `DEVUELTO`.
- [ ] Repetir la devolución conserva el estado `DEVUELTO` y devuelve 200.
- [ ] Los resultados se ordenan por ID ascendente.
- [ ] Las páginas empiezan en 0.
- [ ] El tamaño de página debe estar entre 1 y 100.
- [ ] Si se solicita una página vacía, se devuelve una lista vacía con estado 200.
- [ ] Las reglas de negocio se aplican desde el servicio y pueden reutilizarse desde otras interfaces.

## 7. Pruebas obligatorias

Realiza las peticiones inicialmente con Postman y después automatiza las comprobaciones mediante JUnit.

| Escenario | Resultado esperado |
|---|---|
| Registrar un préstamo válido | 201 y estado ACTIVO. |
| Consultar un préstamo existente | 200 y los datos del préstamo. |
| Enviar un nombre vacío o en blanco | 400. |
| Superar el máximo de caracteres | 400. |
| Consultar un préstamo inexistente | 404. |
| Enviar texto plano al POST | 415. |
| Registrar una devolución | 200 y estado DEVUELTO. |
| Devolver nuevamente el mismo préstamo | 200 y el préstamo permanece DEVUELTO. |
| Filtrar por estado ACTIVO | 200 y únicamente préstamos activos. |
| Consultar una página vacía | 200 y `[]`. |
| Enviar un tamaño de página inválido | 400. |

### Práctica de depuración

Coloca breakpoints en el controlador, el servicio y el repositorio al procesar una creación. Envía un nombre con espacios sobrantes e identifica dónde se transforma el dato. Observa qué métodos se alcanzan cuando envías un nombre en blanco o un tipo de contenido incorrecto.

## 8. Orden recomendado de desarrollo

- [ ] Configurar Spring Boot y Maven.
- [ ] Crear los modelos.
- [ ] Crear el esquema SQL.
- [ ] Implementar el repositorio.
- [ ] Implementar las reglas de dominio.
- [ ] Implementar el servicio.
- [ ] Crear los DTO.
- [ ] Implementar el controlador.
- [ ] Manejar las excepciones.
- [ ] Implementar los filtros y la paginación.
- [ ] Probar los endpoints con Postman.
- [ ] Inspeccionar la ejecución mediante breakpoints.
- [ ] Implementar las pruebas automatizadas.
- [ ] Ejecutar todas las verificaciones con Maven.

### Comandos

Desde la carpeta del nuevo proyecto, compila y ejecuta las pruebas.

```powershell
mvn clean verify
```

Inicia la aplicación.

```powershell
mvn spring-boot:run
```

Prueba la API en `http://localhost:8080/prestamos` si utilizas el puerto 8080. Detén la aplicación con Ctrl+C cuando termines.

## 9. Retos adicionales (opcionales)

Al completar la API básica, puedes practicar los siguientes conceptos.

| Reto | Concepto |
|---|---|
| Crear un `Cliente.java` que pruebe los endpoints automáticamente. | Consumo de APIs HTTP. |
| Incorporar `Idempotency-Key` en la creación de préstamos. | Prevención de duplicados, reintentos y timeouts. |
| Exponer una operación SOAP que utilice el mismo servicio. | Reutilización de la lógica de dominio. |
| Migrar de H2 a PostgreSQL. | Configuración y persistencia de datos. |
| Ejecutar la aplicación mediante Docker. | Contenedores. |

## 10. Criterio de finalización

El proyecto básico estará completo cuando puedas ejecutar la API, superar las pruebas de la sección 7 y explicar cómo recorre cada petición las distintas capas. Comprueba la compilación y las pruebas mediante `mvn clean verify`.
