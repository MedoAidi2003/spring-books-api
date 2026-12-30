# spring-books-api

API REST de gestion de livres, développée pas à pas pour apprendre Spring Boot et les tests logiciels.

> Projet en cours : l'API gère les livres, valide les données reçues et les conserve dans PostgreSQL. La gestion des erreurs arrive.

## Stack

- Java 21
- Spring Boot 4.2.1 (Spring MVC, Spring Data JPA, Bean Validation)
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
| GET | `/books/{isbn}` | Récupère un livre par son ISBN | 200, 400 si l'ISBN est mal formé, 404 si introuvable |
| POST | `/books` | Ajoute un livre | 201 et en-tête `Location`, 400 si les données sont invalides |
| PUT | `/books/{isbn}` | Remplace le titre et l'auteur d'un livre | 200, 400 si l'ISBN ou les données sont invalides, 404 si introuvable |
| DELETE | `/books/{isbn}` | Supprime un livre | 204, 400 si l'ISBN est mal formé, 404 si introuvable |

L'ISBN identifie un livre et ne peut pas être modifié : pour un `PUT`, il figure seulement dans l'URL. L'identifiant interne de la base n'est jamais exposé.

### Règles de validation

| Champ | Règle |
|---|---|
| `isbn` | Obligatoire, exactement 13 chiffres, sans tirets |
| `title` | Obligatoire, non blanc, 255 caractères au maximum |
| `author` | Obligatoire, non blanc, 255 caractères au maximum |

La clé de contrôle de l'ISBN n'est pas vérifiée.

### Limites connues

- Ajouter un ISBN déjà existant est refusé par la base, mais l'API répond encore 500.
- Les réponses 400 n'indiquent pas encore quel champ est invalide.

### Exemples

Ajouter un livre :

```bash
curl -i -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"isbn":"9780132350884","title":"Clean Code","author":"Robert C. Martin"}'
```

Lister les livres :

```bash
curl http://localhost:8080/books
```

Consulter un livre :

```bash
curl -i http://localhost:8080/books/9780132350884
```

Modifier un livre :

```bash
curl -i -X PUT http://localhost:8080/books/9780132350884 \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code, 1re édition","author":"Robert C. Martin"}'
```

Supprimer un livre :

```bash
curl -i -X DELETE http://localhost:8080/books/9780132350884
```

Exemple de livre renvoyé :

```json
{"isbn": "9780132350884", "title": "Clean Code", "author": "Robert C. Martin"}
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
- [x] Validation des données reçues
- [ ] Gestion des erreurs
- [ ] Tests unitaires (JUnit, Mockito, AssertJ)
- [ ] Tests d'intégration (MockMvc, Testcontainers) et couverture JaCoCo