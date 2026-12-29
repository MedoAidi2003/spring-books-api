# spring-books-api

API REST de gestion de livres, développée pas à pas pour apprendre Spring Boot et les tests logiciels.

> Projet en cours : l'API gère les livres et les conserve dans PostgreSQL. La validation et la gestion des erreurs arrivent.

## Stack

- Java 21
- Spring Boot 4.2.1 (Spring MVC, Spring Data JPA)
- PostgreSQL 18, via Docker Compose
- Flyway pour les migrations du schéma
- Maven, via le wrapper `mvnw`

## Prérequis

- JDK 21
- Docker avec Docker Compose

Maven n'a pas besoin d'être installé.

## Lancer l'application

Créer le fichier de configuration local, puis y choisir un mot de passe :

```bash
cp .env.example .env
```

Démarrer la base, puis l'application :

```bash
docker compose up -d
./mvnw spring-boot:run
```

L'application écoute sur http://localhost:8080. Flyway crée le schéma au premier démarrage.

Arrêter la base en gardant les données :

```bash
docker compose down
```

## Endpoints

| Méthode | URL | Description | Réponse |
|---|---|---|---|
| GET | `/books` | Liste tous les livres | 200, `[]` si aucun livre |
| GET | `/books/{isbn}` | Récupère un livre par son ISBN | 200, 404 si introuvable |
| POST | `/books` | Ajoute un livre | 201 et en-tête `Location` |
| PUT | `/books/{isbn}` | Remplace le titre et l'auteur d'un livre | 200, 404 si introuvable |
| DELETE | `/books/{isbn}` | Supprime un livre | 204, 404 si introuvable |

L'ISBN identifie un livre et ne peut pas être modifié : pour un `PUT`, il figure seulement dans l'URL. L'identifiant interne de la base n'est jamais exposé.

Limite connue : ajouter un ISBN déjà existant est refusé par la base, mais l'API répond encore 500.

Ajouter un livre :

```bash
curl -i -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"isbn":"123456","title":"titre 1","author":"author 1"}'
```

Lister les livres :

```bash
curl http://localhost:8080/books
```

Consulter un livre :

```bash
curl -i http://localhost:8080/books/123456
```

Modifier un livre :

```bash
curl -i -X PUT http://localhost:8080/books/123456 \
  -H "Content-Type: application/json" \
  -d '{"title":"nouveau titre","author":"author 1"}'
```

Supprimer un livre :

```bash
curl -i -X DELETE http://localhost:8080/books/123456
```

Exemple de livre renvoyé :

```json
{"isbn": "123456", "title": "titre 1", "author": "author 1"}
```

## Lancer les tests

La base doit être démarrée :

```bash
docker compose up -d
./mvnw test
```

## Feuille de route

- [x] Socle Spring Boot
- [x] API REST des livres
- [x] Persistance avec Spring Data JPA et PostgreSQL
- [x] DTO pour séparer le contrat de l'API de l'entité
- [ ] Validation et gestion des erreurs
- [ ] Tests unitaires (JUnit, Mockito, AssertJ)
- [ ] Tests d'intégration (MockMvc, Testcontainers) et couverture JaCoCo