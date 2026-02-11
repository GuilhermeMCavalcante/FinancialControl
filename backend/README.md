# Backend (Spring Boot)

## Requisitos
- Java 21+
- Maven 3.9+
- Postgres via `docker compose`

## Rodando
```bash
docker compose up -d
cd backend
mvn spring-boot:run
```

Swagger: http://localhost:8080/swagger-ui/index.html

## Credenciais seed
- admin@local.dev / 123456
- user@local.dev / 123456

## Exemplos curl
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@local.dev","password":"123456"}'
```
```bash
curl http://localhost:8080/dashboard?month=$(date +%Y-%m) \
  -H "Authorization: Bearer <TOKEN>"
```
