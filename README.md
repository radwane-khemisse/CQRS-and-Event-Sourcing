# CQRS & Event Sourcing

Application Spring Boot qui illustre CQRS + Event Sourcing pour des comptes bancaires. Les commandes ecrivent des evenements (create, credit, debit, update status) et les requetes lisent les projections dans PostgreSQL. Swagger expose l API.

## Pile technique
- Java 21, Spring Boot 3.5, Maven
- Axon Framework
- PostgreSQL + pgAdmin (Docker Compose)
- Swagger / Springdoc

## Demarrage rapide
1) Lancer Postgres + pgAdmin :
```bash
docker compose -f compose.yaml up -d
```

2) Lancer l application :
```bash
./mvnw spring-boot:run
```

3) Ouvrir Swagger :
```
http://localhost:8066/swagger-ui/index.html
```

## Endpoints utiles
Commandes :
- `POST /commands/accounts/add`
- `POST /commands/accounts/credit`
- `POST /commands/accounts/debit`
- `PUT /commands/accounts/updateStatus`
- `GET /commands/accounts/events/{accountId}`

Requetes :
- `GET /query/accounts/all`
- `GET /query/accounts/statement/{accountId}`
- `GET /query/accounts/watch/{accountId}`

## Captures
Swagger UI :

![Swagger UI](images/swagger-ui.png)

Creation compte (requete) :

![Create account](images/create-account.png)

Creation compte (reponse) :

![Create account response](images/create-account_response.png)

Credit compte (requete) :

![Credit account](images/credit-account.png)

Credit compte (reponse) :

![Credit account response](images/credit-account-response.png)

Evenements du compte :

![Account events](images/account-events.png)

Evenements (exemple de reponse) :

![Account events response](images/account-events_response.png)

Tables PostgreSQL (pgAdmin) :

![Tables](images/tables.png)
