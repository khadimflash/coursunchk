# coursunchk

API REST de gestion de **clients**, **produits** et **commandes**, développée avec Spring Boot dans le cadre de la formation UNCHK.

## Stack technique

- Java 17
- Spring Boot 4.1 (Web MVC, Data JPA, Validation)
- MySQL 8.4 (via Docker)
- Lombok
- Maven (wrapper inclus)

## Prérequis

- JDK 17 ou supérieur
- Docker et Docker Compose (pour la base de données)

## Lancer le projet

```bash
# 1. Démarrer MySQL
docker compose up -d

# 2. Lancer l'application
./mvnw spring-boot:run
```

L'API est disponible sur `http://localhost:8080`.

Les tables sont créées automatiquement au démarrage (`ddl-auto: update`).

> **Configuration** : les identifiants MySQL de `application.yaml` et de `docker-compose.yml` sont des valeurs de développement local. Ne les réutilisez pas en production.

## Modèle de données

```
Client 1 ────── * Order 1 ────── * OrderDetails * ────── 1 Product
```

- Un **client** passe plusieurs **commandes**.
- Une **commande** contient plusieurs lignes (**OrderDetails**), une par produit.
- `OrderDetails` est la classe d'association entre `Order` et `Product` : elle porte la quantité et le prix unitaire **figé au moment de la commande**.
- Le prix est toujours lu en base par le serveur, jamais envoyé par le client.

## Endpoints

Préfixe : `/api/v1`

### Clients

| Méthode | URL | Description |
|---|---|---|
| POST | `/clients` | Créer un client |
| GET | `/clients` | Lister les clients (paginé) |
| GET | `/clients/{id}` | Détail d'un client |
| PUT | `/clients/{id}` | Modifier un client |
| DELETE | `/clients/{id}` | Supprimer un client |
| GET | `/clients/{id}/orders` | Commandes d'un client (paginé) |

### Produits

| Méthode | URL | Description |
|---|---|---|
| POST | `/products` | Créer un produit |
| GET | `/products` | Lister les produits (paginé) |
| GET | `/products/{id}` | Détail d'un produit |
| PUT | `/products/{id}` | Modifier un produit |
| DELETE | `/products/{id}` | Supprimer un produit |

### Commandes

| Méthode | URL | Description |
|---|---|---|
| POST | `/orders` | Passer une commande |
| GET | `/orders` | Lister les commandes (paginé) |
| GET | `/orders/{id}` | Détail d'une commande avec ses lignes |
| PATCH | `/orders/{id}/status` | Changer le statut (`PENDING`, `PAID`, `SHIPPED`, `CANCELLED`) |

La pagination se règle avec `?page=0&size=20&sort=champ,asc` (100 éléments maximum par page).

## Exemples

Créer un client :

```bash
curl -X POST http://localhost:8080/api/v1/clients \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Khadim","lastName":"Gning","email":"khadim@example.com"}'
```

Créer un produit :

```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Maillot","price":2500.50,"category":"sport"}'
```

Passer une commande :

```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{"clientId":1,"lines":[{"productId":1,"quantity":3}]}'
```

## Gestion des erreurs

Les erreurs sont renvoyées au format JSON (RFC 9457) :

| Code | Cas |
|---|---|
| 400 | Données invalides, JSON mal formé, champ de tri inconnu |
| 404 | Client, produit ou commande introuvable |
| 409 | Doublon (email, nom de produit) ou élément encore utilisé |

Exemple pour une validation :

```json
{
  "status": 400,
  "detail": "Données invalides",
  "errors": { "email": "Format email invalid" }
}
```

## Structure du projet

```
src/main/java/sn/unchk/coursunchk/
├── controller/   # endpoints REST
├── services/     # logique métier et transactions
├── repository/   # accès aux données (Spring Data JPA)
├── entity/       # entités JPA
├── dto/          # objets d'entrée et de sortie de l'API
├── mapper/       # conversion entité <-> DTO
└── exception/    # exceptions métier et gestion globale des erreurs
```

## Pistes d'amélioration

- Authentification et rôles (Spring Security)
- Tests automatisés
- Migrations de base de données avec Flyway
- Gestion du stock
- Documentation OpenAPI / Swagger
