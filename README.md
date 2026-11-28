# Products API

A Spring Boot REST API built with Java 21.

## Package structure

- `controller` - REST endpoints
- `service` - application operations
- `repository` - product persistence abstraction
- `model` - product and customer data classes

## Run

```bash
./mvnw spring-boot:run
```

Then open <http://localhost:8080/hello> or <http://localhost:8080/products>.

## Test

```bash
./mvnw test
```
