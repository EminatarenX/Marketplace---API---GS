# Marketplace API

API REST para la gestión de productos, desarrollada con Spring Boot y siguiendo una arquitectura hexagonal.

## Tecnologías Utilizadas

- **Spring Boot 4.0.0-M1**
- **Java 17**
- **Maven**
- **JUnit 5** & **Mockito**
- **JaCoCo**
- **SonarQube 9.9**
- **Docker**
- **Lombok**

## Estructura del Proyecto

El proyecto sigue los principios de la arquitectura hexagonal (o de puertos y adaptadores) para separar el núcleo de la lógica de negocio de los detalles de infraestructura.

```
src/
├── main/java/com/elektra/marketplace/
│   ├── application/          # Casos de uso y DTOs
│   ├── domain/               # Entidades, repositorios (interfaces) y reglas de negocio
│   └── infrastructure/       # Adaptadores (controladores, persistencia) y configuración
└── test/java/                # Pruebas unitarias
```

## Guía de Ejecución

### Script Automatizado

Para ejecutar todo el proceso de una vez:

```bash
./run-tests-and-sonar.sh
```

Este script automatiza:
- Levantar SonarQube
- Ejecutar pruebas con cobertura
- Ejecutar análisis de SonarQube
- Construir imagen Docker
- Generar imagen .tar

## Endpoints de la API

### Productos

- `GET /api/v1/products` - Obtener todos los productos
- `GET /api/v1/products/{id}` - Obtener producto por ID
- `POST /api/v1/products` - Crear nuevo producto
- `PUT /api/v1/products/{id}` - Actualizar producto
- `DELETE /api/v1/products/{id}` - Eliminar producto

### Status

- `GET /api/status` - Estado de la aplicación

## Pruebas

### Ejecutar todas las pruebas
```bash
mvn test
```

### Ver reporte de cobertura
```bash
mvn jacoco:report
```
Abrir: `target/site/jacoco/index.html`

### Pruebas específicas
```bash
mvn test -Dtest=ProductServiceUseCaseTest
```


### Construir imagen
```bash
docker build -t marketplace:latest .
```

### Ejecutar aplicación
```bash
docker-compose up
```

### Ejecutar solo la aplicación
```bash
docker run -p 8080:8080 marketplace:latest
```

## Estructura del Proyecto

```
src/
├── main/java/com/elektra/marketplace/
│   ├── application/          # Casos de uso
│   ├── domain/              # Entidades y reglas de negocio
│   └── infrastructure/      # Adaptadores y configuración
└── test/java/               # Pruebas unitarias
```
