# spring-books-api

API REST de gestion de livres, développée pas à pas pour apprendre Spring Boot et les tests logiciels.

> Projet en cours : le socle Spring Boot est en place, les premiers endpoints arrivent.

## Stack

- Java 21
- Spring Boot 4.2.1 (Spring MVC)
- Maven, via le wrapper `mvnw`

## Prérequis

- JDK 21

Maven n'a pas besoin d'être installé.

## Lancer l'application

```bash
./mvnw spring-boot:run
```

L'application écoute sur http://localhost:8080. Aucune route n'est encore définie : une réponse 404 est normale.

## Lancer les tests

```bash
./mvnw test
```

## Feuille de route

- [x] Socle Spring Boot
- [ ] API REST des livres
- [ ] Persistance avec Spring Data JPA et PostgreSQL
- [ ] Validation et gestion des erreurs
- [ ] Tests unitaires (JUnit, Mockito, AssertJ)
- [ ] Tests d'intégration (MockMvc, Testcontainers) et couverture JaCoCo