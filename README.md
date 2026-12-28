# spring-books-api

API REST de gestion de livres, développée pas à pas pour apprendre Spring Boot et les tests logiciels.

> Projet en cours : l'API permet de lister, consulter, ajouter, modifier et supprimer des livres. La persistance en base arrive.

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

L'application écoute sur http://localhost:8080. Les livres sont stockés en mémoire : les changements sont perdus à chaque redémarrage.

## Endpoints

| Méthode | URL | Description | Réponse |
|---|---|---|---|
| GET | `/books` | Liste tous les livres | 200, `[]` si aucun livre |
| GET | `/books/{isbn}` | Récupère un livre par son ISBN | 200, 404 si introuvable |
| POST | `/books` | Ajoute un livre | 201 et en-tête `Location` |
| PUT | `/books/{isbn}` | Remplace un livre | 200, 400 si les ISBN diffèrent, 404 si introuvable |
| DELETE | `/books/{isbn}` | Supprime un livre | 204, 404 si introuvable |

Lister les livres :

```bash
curl http://localhost:8080/books
```

Consulter un livre :

```bash
curl -i http://localhost:8080/books/123456
```

Ajouter un livre :

```bash
curl -i -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"isbn":"123458","title":"titre 3","author":"author 3"}'
```

Modifier un livre :

```bash
curl -i -X PUT http://localhost:8080/books/123456 \
  -H "Content-Type: application/json" \
  -d '{"isbn":"123456","title":"nouveau titre","author":"author 1"}'
```

Supprimer un livre :

```bash
curl -i -X DELETE http://localhost:8080/books/123457
```

Exemple de livre renvoyé :

```json
{"isbn": "123456", "title": "titre 1", "author": "author 1"}
```

## Lancer les tests

```bash
./mvnw test
```

## Feuille de route

- [x] Socle Spring Boot
- [x] API REST des livres
- [ ] Persistance avec Spring Data JPA et PostgreSQL
- [ ] Validation et gestion des erreurs
- [ ] Tests unitaires (JUnit, Mockito, AssertJ)
- [ ] Tests d'intégration (MockMvc, Testcontainers) et couverture JaCoCo