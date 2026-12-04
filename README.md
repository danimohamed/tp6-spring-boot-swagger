# TP 6 — Spring Boot et Swagger

Microservice `student-management` en **Spring Boot 3.2** : `JpaRepository`, couche service, contrôleur REST
et documentation interactive **Swagger / OpenAPI 3** (springdoc-openapi), persisté dans **MySQL 8**.

## Application Startup

![Application Startup](screenshots/01-application-startup.png)

## Swagger UI — documentation de l'API

![Swagger UI](screenshots/02-swagger-ui.png)

## Exécution d'un endpoint depuis Swagger

![Swagger Execute](screenshots/03-swagger-execute.png)

![Swagger Response](screenshots/04-swagger-response.png)

## Tests des endpoints REST

![API Execution](screenshots/05-api-execution.png)

## Endpoints

| Méthode | Endpoint | Réponse |
|---|---|---|
| POST | `/students/save` | `201 Created` |
| GET | `/students/all` | `200 OK` |
| GET | `/students/{id}` | `200 OK` / `404` |
| PUT | `/students/{id}` | `200 OK` |
| DELETE | `/students/delete/{id}` | `204 No Content` / `404` |
| GET | `/students/count` | `200 OK` |
| GET | `/students/byYear` | `200 OK` |
| GET | `/students/search?q=` | `200 OK` |

## Exécution

```bash
docker run -d --name mlia-mysql -p 3307:3306 \
  -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=studentdb mysql:8.0

mvn clean package
java -jar target/student-management.jar --server.port=8094
```

- Swagger UI : `http://localhost:8094/swagger-ui.html`
- OpenAPI JSON : `http://localhost:8094/v3/api-docs`

## Stack

| Composant | Version |
|---|---|
| Spring Boot | 3.2.5 |
| springdoc-openapi | 2.3.0 |
| MySQL | 8.0 |
| Java | 21 |
