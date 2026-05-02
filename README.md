# Shopping Cart Spring Boot Application

This project is a starter shopping cart backend built with:

- Spring Web MVC
- Spring Security (HTTP Basic)
- Spring Data MongoDB

## Credentials

- Username: `shopper`
- Password: `password123`

## Run

### 1) Start MongoDB with Docker Compose

```bash
docker compose up -d
```

### 2) Run Spring Boot app

Use Maven Wrapper (no global Maven install needed):

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## API

Public endpoints:
- `GET /api/products`

Authenticated endpoints:
- `POST /api/products`
- `GET /api/carts/{userId}`
- `POST /api/carts/{userId}/items?productId=<id>&quantity=1`
- `DELETE /api/carts/{userId}/items/{productId}`
- `DELETE /api/carts/{userId}/items`
