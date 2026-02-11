# FinancialControl Monorepo

Monorepo com backend Spring Boot 3 + frontend Next.js para controle financeiro multiusuário.

## Estrutura
- `backend/`: API Java (JWT, Flyway, Postgres, Swagger)
- `frontend/`: web app Next.js + Tailwind
- `docker-compose.yml`: Postgres local

## Subir ambiente local
```bash
docker compose up -d
```

## Rodar backend
```bash
cd backend
mvn spring-boot:run
```
Acesse o Swagger em `http://localhost:8080/swagger-ui/index.html`.

## Rodar frontend
```bash
cd frontend
cp .env.local.example .env.local
npm install
npm run dev
```
Acesse em `http://localhost:3000`.

## Fluxo recomendado
1. Registrar usuário em `/register` ou usar seed (`user@local.dev` / `123456`).
2. Fazer login em `/login`.
3. Criar categorias, lançamentos, faturas, fixas e orçamentos.
4. Acompanhar resumo no `/dashboard`.

## Segurança frontend
A implementação local armazena JWT em `localStorage` para simplificar. **Risco**: token acessível por JavaScript em caso de XSS. TODO: migrar para cookie `httpOnly` com proxy/API route no Next.js.
