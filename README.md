# REST Assured API Test Automation (reqres.in)

![API Tests](https://github.com/Priya-Projects/RestAssured-API-Automation/actions/workflows/maven-tests.yml/badge.svg)

API tests for the [reqres.in](https://reqres.in) users endpoint, covering GET, POST, PUT, PATCH and DELETE.

## Tech stack
Java 8, REST Assured, TestNG, Maven, Jackson, GitHub Actions

## What is tested
- GET: users list (page 2) and a single user
- POST: create a user (status 201, name, job, id and createdAt returned)
- PUT: full update of a user (status 200, updated values, updatedAt)
- PATCH: partial update of the job field
- DELETE: delete a user (status 204, empty body)
- Chained flow: create a user, read the returned id, and use it in a PUT request

## Project structure
```
src/test/java/com/RestCRUD/RestCRUDTest.java   test class
testng.xml                                     TestNG suite
pom.xml                                        dependencies and Surefire config
.github/workflows/maven-tests.yml              CI pipeline
```

## Run the tests
```
mvn test
```
Test reports are written to `target/surefire-reports`. The same command runs in GitHub Actions on every push.

## Notes
reqres.in is a mock API ("persisted": false): it echoes requests without saving data.
Chained create, update and delete flows therefore only check the mechanics,
not real state. The shared demo also has rate limits (HTTP 429).