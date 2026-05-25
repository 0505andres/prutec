# Polizas API (Spring Boot + SQLite + Docker)

Proyecto ejemplo con servicios REST: `polizas`, `riesgos` y `core-mock`.

Características:
- Spring Boot (Java 17)
- SQLite como base de datos (archivo `./data/polizas.db`)
- Swagger / OpenAPI con `springdoc-openapi`
- `core-mock` protegido por header `x-api-key: 123456`
- Dockerfile y docker-compose para contenedorización

Uso rápido (local):

1) Construir con Maven:

```bash
mvn -B package
```

2) Ejecutar jar:

```bash
java -jar target/polizas-api-0.0.1-SNAPSHOT.jar
```

3) Ejecutar con Docker Compose:

```bash
docker compose up --build
```

La API quedará en http://localhost:8080
La documentación Swagger UI en http://localhost:8080/swagger-ui.html

Endpoints principales:
- GET/POST/PUT/DELETE /polizas
- GET/POST/PUT/DELETE /riesgos
- GET /core-mock/status (y /core-mock/data) — requiere header `x-api-key: 123456`

## Librerías y versiones

- **Spring Boot (parent)**: 3.1.4 (maneja versiones de starters no especificadas)
- **spring-boot-starter-web**: (versión gestionada por Spring Boot)
- **spring-boot-starter-data-jpa**: (versión gestionada por Spring Boot)
- **sqlite-jdbc**: 3.41.2.1
- **hibernate-core**: 6.6.29.Final
- **hibernate-community-dialects**: 6.6.29.Final
- **hibernate-validator**: (versión gestionada por Spring Boot)
- **modelmapper**: 3.1.1
- **springdoc-openapi-starter-webmvc-ui**: 2.8.6 (nota: en `pom.xml` aparece también la versión 2.1.0 — se recomienda unificar a la versión más reciente)
- **jackson-datatype-jsr310**: (gestinado por Spring Boot/Jackson)
- **janino**: 3.1.9
- **spring-boot-starter-validation**: (gestionado por Spring Boot)
- **jakarta.validation-api**: 3.0.2
- **spring-boot-starter-test**: (scope `test`, gestionado por Spring Boot)

> Nota: las dependencias sin versión explícita están gestionadas por el `spring-boot-starter-parent` (3.1.4). Si necesitas versiones concretas, añade la versión en el `pom.xml`.

## Despliegue

Requisitos previos:
- Java 17
- Maven
- (para la versión Docker) Docker y Docker Compose

### Despliegue sin Docker

1. Compilar el proyecto:

```bash
mvn -B package
```

2. Ejecutar el jar generado:

```bash
java -jar target/polizas-api-0.0.1-SNAPSHOT.jar
```

Alternativa (ejecución con Maven):

```bash
mvn spring-boot:run
```

Por defecto la aplicación usa la base de datos SQLite en `./data/polizas.db`. Asegúrate de que la carpeta `data/` exista y tenga permisos de escritura cuando ejecutes localmente.

### Despliegue con Docker

Usando `Dockerfile` (construye la imagen y ejecuta un contenedor):

Linux / macOS:
```bash
docker build -t polizas-api:latest .
docker run -p 8080:8080 -v $(pwd)/data:/app/data polizas-api:latest
```

Windows PowerShell:
```powershell
docker build -t polizas-api:latest .
docker run -p 8080:8080 -v ${PWD}\data:/app/data polizas-api:latest
```

Usando `docker-compose` (si prefieres orquestación):

```bash
docker compose up --build
```

Detener y limpiar:

```bash
docker compose down
```

### Notas y recomendaciones
- Si usas contenedor y quieres persistencia de la base de datos, monta la carpeta `data/` del host como volumen (ejemplos arriba).
- Revisa el `pom.xml` para resolver la duplicación de `springdoc-openapi-starter-webmvc-ui` (aparecen dos versiones); unifica a la versión que prefieras.

