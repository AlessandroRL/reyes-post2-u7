# Taller de Arquitectura Hexagonal con Spring Boot

Proyecto Java Maven que implementa una API REST de productos siguiendo arquitectura hexagonal.

## Estructura del proyecto

```text
com.example.hexagonal/
├── domain/
│   ├── model/
│   │   └── Producto.java
│   ├── port/
│   │   ├── in/
│   │   │   ├── CrearProductoUseCase.java
│   │   │   ├── ListarProductosUseCase.java
│   │   │   └── ActualizarStockUseCase.java
│   │   └── out/
│   │       └── ProductoRepositoryPort.java
│   ├── service/
│   │   └── ProductoDomainService.java
│   └── exception/
│       ├── PrecioInvalidoException.java
│       ├── ProductoNotFoundException.java
│       └── StockInsuficienteException.java
├── adapter/
│   ├── in/
│   │   └── web/
│   │       ├── ProductoController.java
│   │       ├── ApiErrorResponse.java
│   │       └── ApiExceptionHandler.java
│   └── out/
│       └── persistence/
│           ├── ProductoJpaEntity.java
│           ├── ProductoJpaRepository.java
│           └── ProductoRepositoryAdapter.java
├── config/
│   └── BeanConfiguration.java
└── HexagonalApplication.java
```

## Requisitos cumplidos

- El dominio no importa clases de Spring ni de JPA.
- Los puertos de entrada y salida están separados en `domain/port/in` y `domain/port/out`.
- `ProductoDomainService` es una clase Java pura y se registra por configuración.
- La entidad JPA vive solo en el adaptador de persistencia.
- El controlador REST traduce HTTP a casos de uso.
- Hay manejo de errores para respuestas 400 y 404.
- Existen pruebas unitarias y de integración para el dominio, el adaptador y el controlador.

## Ejecución local

### 1. Compilar

```bash
mvn clean package
```

### 2. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080
```

## Endpoints

### GET /api/productos
Devuelve la lista de productos.

Ejemplo de respuesta:

```json
[]
```

### GET /api/productos/{id}
Busca un producto por id.

### POST /api/productos
Crea un producto.

Ejemplo de body:

```json
{
  "nombre": "Laptop",
  "descripcion": "Portátil de alto rendimiento",
  "precio": 2500.00,
  "stock": 10
}
```

### PATCH /api/productos/{id}/stock?cantidad=3
Reduce el stock de un producto.

## Pruebas automatizadas

### Dominio puro
La clase `ProductoDomainService` se prueba sin levantar Spring.

### Persistencia
`ProductoRepositoryAdapterTest` verifica la traducción entre `Producto` y `ProductoJpaEntity`.

### API REST
`ProductoControllerTest` valida respuestas HTTP exitosas y manejo de error para stock insuficiente.

## Evidencias en Postman

Guarda las capturas PNG en la carpeta `evidencias/`.

Capturas sugeridas:

- `evidencias/01-get-productos-vacio.png`
- `evidencias/02-post-producto-creado.png`
- `evidencias/03-patch-stock-error.png`
- `evidencias/04-get-productos-con-datos.png`

### Comandos para preparar la API antes de capturar

1. Compilar:

```bash
mvn clean package
```

2. Levantar la API:

```bash
mvn spring-boot:run
```

3. En Postman, ejecutar estas peticiones en este orden:

- `GET http://localhost:8080/api/productos`
- `POST http://localhost:8080/api/productos`
- `PATCH http://localhost:8080/api/productos/1/stock?cantidad=99`

## Paso a paso del taller

### Paso 1. Crear la estructura
Crear el proyecto Maven y las carpetas del dominio, adaptadores y configuración.

### Paso 2. Crear el dominio puro
Implementar `Producto`, las excepciones y los puertos.

### Paso 3. Implementar el servicio de dominio
Crear `ProductoDomainService` como clase Java pura.

### Paso 4. Crear el adaptador de persistencia
Implementar `ProductoJpaEntity`, `ProductoJpaRepository` y `ProductoRepositoryAdapter`.

### Paso 5. Crear el adaptador web
Implementar `ProductoController` y el manejo de errores.

### Paso 6. Registrar beans
Configurar `BeanConfiguration` para construir el servicio de dominio.

### Paso 7. Validar con pruebas
Ejecutar `mvn clean package` y revisar las pruebas.

### Paso 8. Tomar capturas en Postman
Generar las evidencias PNG y guardarlas en `evidencias/`.

### Paso 9. Hacer commits mínimos
Se recomienda este flujo de commits:

1. `chore: crear estructura hexagonal y dominio puro`
2. `feat: implementar persistencia jpa y adaptador web`
3. `test: agregar pruebas y documentación del taller`

### Paso 10. Subir al repositorio

```bash
git add .
git commit -m "<mensaje>"
git remote add origin <URL_DEL_REPOSITORIO>
git push -u origin main
```

## Nota sobre las capturas

Cuando llegues a la parte de evidencias, detén el proceso de documentación y genera las capturas desde Postman con los comandos indicados. Luego coloca los PNG en `evidencias/` y vuelve a ejecutar la compilación si cambiaste algo.
