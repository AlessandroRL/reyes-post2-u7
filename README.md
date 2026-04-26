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

- Dominio puro sin dependencias de Spring ni JPA.
- Puertos de entrada y salida separados en `domain/port/in` y `domain/port/out`.
- Servicio de dominio registrado mediante configuración explícita.
- Entidad JPA aislada en el adaptador de persistencia.
- Adaptador web REST que traduce HTTP a casos de uso.
- Manejo de errores para respuestas `400` y `404`.
- Pruebas unitarias y de integración para dominio, persistencia y API.

## Ejecución local

```bash
mvn clean package
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

### GET /api/productos
Devuelve la lista de productos.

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

- `ProductoDomainServiceTest` verifica la lógica del dominio sin levantar Spring.
- `ProductoRepositoryAdapterTest` valida la traducción entre `Producto` y `ProductoJpaEntity`.
- `ProductoControllerTest` comprueba respuestas HTTP exitosas y el manejo de errores.

## Evidencias en Postman

Las capturas PNG están disponibles en la carpeta `evidencias/` y se muestran a continuación.

### 1. Lista inicial vacía

La respuesta inicial del endpoint `GET /api/productos` debe devolver `200 OK` con un arreglo vacío.

![GET productos vacío](evidencias/01-get-productos-vacio.png)

### 2. Creación de producto

La petición `POST /api/productos` debe devolver `201 Created` y mostrar el producto guardado con `id` generado.

![POST producto creado](evidencias/02-post-producto-creado.png)

### 3. Error por stock insuficiente

La petición `PATCH /api/productos/{id}/stock?cantidad=99` debe devolver `400 Bad Request` cuando la cantidad solicitada supera el stock disponible.

![PATCH stock error](evidencias/03-patch-stock-error.png)

### 4. Lista con datos persistidos

Después de crear productos, `GET /api/productos` debe devolver una lista con datos reales almacenados en la base de datos.

![GET productos con datos](evidencias/04-get-productos-con-datos.png)

## Commits realizados

1. `chore: crear estructura hexagonal y dominio puro`
2. `feat: implementar persistencia jpa y adaptador web`
3. `test: agregar pruebas y documentación del taller`
