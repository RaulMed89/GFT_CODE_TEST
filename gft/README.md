# GFT Ecommerce Price API

API REST en Spring Boot para consultar el precio aplicable a un producto según la cadena y la fecha.

## Requisitos

- Java 17
- Gradle Wrapper incluido

## Ejecución

```bash
./gradlew bootRun
```

La aplicación se inicia en `http://localhost:8080`.

## Endpoint

```http
GET /Ecommerce/PriceRule/price
```

Parámetros:

- `brandId`
- `productId`
- `applicationDate` en formato ISO date-time

Ejemplo:

```http
GET http://localhost:8080/Ecommerce/PriceRule/price?brandId=1&productId=35455&applicationDate=2020-06-14T16:00:00
```

## Tests

```bash
./gradlew test
```

## Documentación

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI: `http://localhost:8080/v3/api-docs`
- Colección Postman: `postman/GFT-Ecommerce.postman_collection.json`

## Arquitectura

El proyecto utiliza arquitectura hexagonal y una base de datos H2 en memoria inicializada con los datos del ejercicio.
