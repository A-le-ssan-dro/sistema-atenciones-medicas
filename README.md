# Sistema de Gestión de Atenciones Médicas

## Descripción
Sistema desarrollado como proyecto académico para gestionar atenciones médicas mediante una API REST. Permite registrar, consultar, actualizar y eliminar atenciones médicas.

## Tecnologías utilizadas
- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- SQL Server 2025
- Maven
- IntelliJ IDEA
- Postman

## Funcionalidades
- Registrar una atención médica.
- Listar todas las atenciones.
- Consultar una atención por su ID.
- Actualizar los datos de una atención.
- Eliminar una atención.

## Estructura del proyecto
- `entity`: contiene la entidad Atencion.
- `repository`: acceso a la base de datos.
- `controller`: endpoints de la API REST.
- `config`: configuración de seguridad.

## Base de datos
- Nombre: `SistemaAtencionesDB`
- Motor: Microsoft SQL Server.
- Tabla principal: `atenciones`.

## Ejecución del proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/A-le-ssan-dro/sistema-atenciones-medicas.git
   ```

2. Abrir el proyecto en IntelliJ IDEA.

3. Configurar las credenciales de SQL Server en `application.properties`.

4. Ejecutar desde la terminal:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

5. El servidor estará disponible en:
   `http://localhost:8080`

## Endpoints principales

| Método | Endpoint | Función |
|---|---|---|
| GET | `/api/prueba` | Verificar funcionamiento |
| GET | `/api/atenciones` | Listar atenciones |
| GET | `/api/atenciones/{id}` | Buscar por ID |
| POST | `/api/atenciones` | Registrar atención |
| PUT | `/api/atenciones/{id}` | Actualizar atención |
| DELETE | `/api/atenciones/{id}` | Eliminar atención |

## Pruebas
Las pruebas de los endpoints se realizaron utilizando Postman. La colección se encuentra en la carpeta `postman` del repositorio.

## Autor
Proyecto académico – Ingeniería de Sistemas  
Universidad Nacional de San Cristóbal de Huamanga  
Ayacucho – Perú, 2026
