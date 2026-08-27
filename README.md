# Proyecto Integrador ADA

## Implement the persistence layer with Spring Data MongoDB

This part of project demonstrates how to build a simple CRUD service using Spring Boot, Spring Data MongoDB, and MongoDB Atlas as the cloud database.

### Endpoints
- POST /users → Create a new user

- GET /users → Retrieve all users

- GET /users/{id} → Retrieve a user by ID

- PUT /users/{id} → Update a user

- DELETE /users/{id} → Delete a user

### Verification

1. **Postman test.** Send a POST /users request with JSON body:

![img.png](images/img.png)

2. **MongoDB Atlas.** Open Database → DataExplorer → Cluster → nameDB → nameTable in Atlas.

![img_1.png](images/img_1.png)