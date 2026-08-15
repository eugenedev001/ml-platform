# Plateforme de gestion de datasets et de modèles de Machine Learning

Projet réalisé dans le cadre du devoir pratique **Spring Boot & Angular (PrimeNG 17)** — Master
Intelligence Artificielle, Développement Full-Stack.

L'application permet à des chercheurs de cataloguer des **datasets**, des **modèles de Machine
Learning** et des **expérimentations** associant un modèle à un dataset avec ses métriques de
performance (accuracy, f1-score, durée d'entraînement).

## Structure du dépôt

```
ml-platform/
├── backend/     API REST Spring Boot (Java 17, Maven)
├── frontend/    Application Angular 17 + PrimeNG 17
└── README.md
```

## Modèle de données

| Entité              | Attributs principaux                                                                 |
|----------------------|---------------------------------------------------------------------------------------|
| **Dataset**          | id, nom, description, source, nombreObservations, format (CSV/JSON/IMAGES/…), dateAjout |
| **ModeleML**         | id, nom, type (CLASSIFICATION/REGRESSION/CLUSTERING/AUTRE), algorithme, version, dateCreation |
| **Experimentation**  | id, dataset (relation), modele (relation), accuracy, f1Score, dureeEntrainement, dateExecution |

Relations : une `Experimentation` référence exactement un `Dataset` et un `ModeleML`
(`@ManyToOne`) ; un `Dataset` et un `ModeleML` peuvent être liés à plusieurs expérimentations
(`@OneToMany` inverses).

## Backend — Spring Boot

**Stack** : Spring Boot 3.3, Java 17, Spring Data JPA, Spring Validation (jakarta.validation),
base H2 en mémoire, springdoc-openapi (Swagger), Lombok.

**Architecture en couches** : `controller` → `service` → `repository` / `entity` + `dto` +
`exception` (gestion centralisée via `@RestControllerAdvice`).

### Lancer le backend (IntelliJ ou ligne de commande)

Prérequis : JDK 17+, Maven (ou le wrapper Maven fourni par votre IDE).

**Depuis IntelliJ IDEA** : ouvrir le dossier `backend` comme projet Maven, laisser IntelliJ
télécharger les dépendances, puis lancer la classe `MlPlatformApplication`.

**En ligne de commande** :

```bash
cd backend
mvn spring-boot:run
```

Le serveur démarre sur **http://localhost:8080**.

- API REST : `http://localhost:8080/api/datasets`, `/api/modeles`, `/api/experimentations`
- Swagger UI : `http://localhost:8080/swagger-ui.html`
- Console H2 : `http://localhost:8080/h2-console` (JDBC URL : `jdbc:h2:mem:mlplatformdb`,
  utilisateur `sa`, mot de passe vide)

La base H2 est réinitialisée à chaque démarrage (`ddl-auto: create-drop`) et pré-remplie avec
quelques données de démonstration (`src/main/resources/data.sql`).

### Endpoints REST

Pour chacune des trois ressources (`datasets`, `modeles`, `experimentations`) :

| Méthode | URL                        | Description                     |
|---------|----------------------------|----------------------------------|
| GET     | `/api/{ressource}`         | Lister                           |
| GET     | `/api/{ressource}/{id}`    | Récupérer par id                 |
| POST    | `/api/{ressource}`         | Créer                            |
| PUT     | `/api/{ressource}/{id}`    | Mettre à jour                    |
| DELETE  | `/api/{ressource}/{id}`    | Supprimer                        |

Les erreurs (404, validation 400, etc.) sont renvoyées dans un format structuré :

```json
{
  "horodatage": "2026-08-14T10:15:30",
  "code": 400,
  "erreur": "Bad Request",
  "message": "Une ou plusieurs erreurs de validation sont présentes dans la requête",
  "chemin": "/api/experimentations",
  "erreursValidation": { "accuracy": "L'accuracy doit être comprise entre 0 et 1" }
}
```

## Frontend — Angular 17 + PrimeNG 17

**Stack** : Angular 17 (composants standalone), PrimeNG 17, ReactiveFormsModule, HttpClient.

**Organisation** :
- `core/models` : interfaces TypeScript des entités
- `core/services` : un service HTTP par entité (`DatasetService`, `ModeleMLService`,
  `ExperimentationService`)
- `features/datasets`, `features/modeles`, `features/experimentations` : un composant par vue,
  chacun avec tableau (`p-table` : pagination, tri, recherche globale), formulaire réactif dans
  une boîte de dialogue (`p-dialog`) pour la création/modification, et confirmation de
  suppression (`ConfirmationService`)

### Lancer le frontend (VS Code)

Prérequis : Node.js 18+ et npm.

```bash
cd frontend
npm install
npm start
```

L'application est servie sur **http://localhost:4200** et consomme l'API du backend
(`http://localhost:8080/api`, configuré dans `src/environments/environment.ts`). Le backend
autorise les requêtes CORS provenant de `http://localhost:4200` (voir `CorsConfig`).

> ⚠️ Le backend doit être démarré avant (ou en même temps que) le frontend pour que les tableaux
> se remplissent correctement.

## Ordre de démarrage recommandé

1. Démarrer le backend (`mvn spring-boot:run` depuis IntelliJ ou le terminal) → vérifier
   `http://localhost:8080/swagger-ui.html`.
2. Démarrer le frontend (`npm start` depuis VS Code ou le terminal) → ouvrir
   `http://localhost:4200`.
3. Naviguer entre les vues **Datasets**, **Modèles ML** et **Expérimentations** via le menu.

## Notes sur la génération de ce projet

Ce code a été généré intégralement (backend et frontend) par un assistant IA à partir du
cahier des charges fourni. Le bac à sable utilisé pour la génération n'ayant pas d'accès réseau
vers Maven Central ni vers le registre npm, le backend n'a **pas** pu être compilé avec
`mvn package` ni le frontend construit avec `npm install` / `ng build` dans cet environnement :
le code a été rédigé et relu manuellement avec soin, mais sa première compilation réelle se
fera sur vos postes (IntelliJ pour le backend, VS Code pour le frontend), qui ont un accès
internet complet. Pensez à corriger tout éventuel écart mineur qui apparaîtrait à la première
compilation (bien qu'aucun ne soit attendu, cela reste une compilation « à blanc » à confirmer
de votre côté) et à vous approprier le code avant l'évaluation, puisque chaque membre du binôme
doit être capable de l'expliquer.
