# Security Service (Auth Microservice)

## Technologies
- Java 17 / Spring Boot 3.4.x
- JJWT (0.11.5)
- Spring Security 6

## Setup
1. Clone the repo.
2. Set your environment variable: `JWT_SECRET_KEY`.
3. Run `mvn spring-boot:run`.

## Endpoints
- `POST /api/auth/signup` - Register user
- `POST /api/auth/login` - Get Token Pair
- `POST /api/auth/logout` - Invalidate Token