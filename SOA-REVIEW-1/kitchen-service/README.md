# Kitchen Service (added to SOA Review project)

This module adds a **Special Dish of the Day** microservice to the existing restaurant project. It does not replace the Order Service order-status workflow.

## Configuration
- Service name: `kitchen-service`
- Port: `8084`
- Eureka: `http://localhost:8761/eureka/`
- Database: existing MySQL database `restaurant_db`; table `special_dishes` is created/updated by JPA.
- Gateway route: `/api/kitchen/**` -> `lb://kitchen-service`
- Access: authenticated CUSTOMER, STAFF and ADMIN users can GET; ADMIN is required for POST, PUT and DELETE.

## Run
From the folder containing the parent `pom.xml`:

```bash
mvn clean install -DskipTests
```

Start in this order, each in a separate terminal:
1. `cd eureka-server` then `mvn spring-boot:run`
2. `cd api-gateway` then `mvn spring-boot:run`
3. `cd KL1.1` then `mvn spring-boot:run`
4. `cd KL2.1` then `mvn spring-boot:run`
5. `cd KL3.1` then `mvn spring-boot:run`
6. `cd kitchen-service` then `mvn spring-boot:run`

For local MySQL defaults, this service reads `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables, falling back to the same local settings used in the existing modules. Set them before running if your local DB credentials differ.

## Test through API Gateway (port 8080)
First login using the existing auth endpoint and copy the `token` from its response. In Postman set Authorization -> Bearer Token.

Create today's dish (ADMIN token):

`POST http://localhost:8080/api/kitchen/special-dish`

```json
{
  "dishName": "Paneer Butter Masala",
  "description": "Paneer cooked in a creamy tomato gravy",
  "price": 220.00,
  "imageUrl": "https://example.com/paneer.jpg"
}
```

Read today's dish (ADMIN, STAFF or CUSTOMER token):

`GET http://localhost:8080/api/kitchen/special-dish/today`

Read all saved special dishes:

`GET http://localhost:8080/api/kitchen/special-dish`

Update a dish (ADMIN):

`PUT http://localhost:8080/api/kitchen/special-dish/1`

Use the same JSON structure as create. Delete (ADMIN):

`DELETE http://localhost:8080/api/kitchen/special-dish/1`

Optional date-specific lookup:

`GET http://localhost:8080/api/kitchen/special-dish/date/2026-11-28`

Expected statuses: create `201`, successful reads/updates `200`, delete `204`, unauthenticated `401`, non-admin mutation `403`, duplicate date `409`, missing dish `404`.

## Important
The Gateway protects the routes; do not expose port 8084 directly to untrusted clients. Rotate any JWT secret or database password that has previously been committed to a public repository, and keep secrets in environment variables.
