# Connect'In v2 - Projet de Migration Back-end

## Résumé du projet
L'objectif du projet est de développer le nouveau back-end de l'application Connect'In — un réseau social d'entreprise — en utilisant une stack technologique basée sur **Java Spring Boot**. Ce développement se fait **en binôme**.
L'application possède **déjà un front-end fonctionnel** issu de la version précédente (Laravel), ce qui impose une contrainte majeure de compatibilité : la nouvelle API Spring Boot devra reproduire fidèlement les routes API existantes et les formats de requêtes/réponses d'origine pour que le front-end existant fonctionne sans la moindre modification. 
Le projet met l'accent sur la conception d'une architecture en couches propre, la sécurité via JWT, l'utilisation de Spring Data JPA avec une base de données MySQL, et la conteneurisation Docker de l'ensemble du système.


# Installations nécessaires à effectuer
- Java 25 (ou version plus récente)
- Base de données MySQL
- Outil de build : Maven ou Gradle
- Docker et Docker Compose
*Bibliothèques et dépendances principales de l'écosystème Spring à ajouter au projet :*
- Spring Boot
- Spring Web
- Spring Data JPA (et Hibernate)
- Spring Security
- JWT pour l'authentification


## Tâches à effectuer

### Architecture, Configuration et Sécurité
*   **Tâche 1 :** Initialiser le projet Spring Boot avec les bonnes dépendances (Web, JPA, MySQL, Security) sous Java 25+.
*   **Tâche 2 :** Structurer l'application avec une architecture logique en couches (Controllers, Services, Repositories, Entities, Configuration, Sécurité, etc.).
*   **Tâche 3 :** Modéliser et implémenter la base de données MySQL et créer le diagramme de base de données.
*   **Tâche 4 :** Mettre en place Spring Security et la gestion de l'authentification par token JWT.

### Gestion des utilisateurs
*   **Tâche 5 :** Implémenter l'inscription d'un nouvel utilisateur.
*   **Tâche 6 :** Implémenter l'authentification (login) renvoyant le token JWT.
*   **Tâche 7 :** Implémenter la consultation du profil utilisateur.
*   **Tâche 8 :** Implémenter la modification du profil utilisateur.
*   **Tâche 9 :** Implémenter le changement de mot de passe utilisateur.
*   **Tâche 10 :** Implémenter la suppression du compte utilisateur. Ceci implique de traiter deux scénarios via le choix de l'utilisateur : suppression de l'ensemble de ses contenus ou conservation sous forme anonymisée. Les informations personnelles et les likes doivent être supprimés dans tous les cas.

### Gestion des publications
*   **Tâche 11 :** Implémenter la publication d'un post (texte + upload d'une image éventuellement).
*   **Tâche 12 :** Implémenter la modification de ses propres publications.
*   **Tâche 13 :** Implémenter la suppression de ses propres publications (avec la suppression en cascade de tous les commentaires associés).
*   **Tâche 14 :** Implémenter le flux d'actualités (consultation de l'ensemble des publications des autres collaborateurs).
*   **Tâche 15 :** Implémenter le système de "Like" sur une publication (limité à un seul like maximum par utilisateur pour un post donné).

### Gestion des commentaires
*   **Tâche 16 :** Implémenter l'ajout d'un commentaire sous une publication existante.
*   **Tâche 17 :** Implémenter la modification de ses propres commentaires.
*   **Tâche 18 :** Implémenter la suppression de ses propres commentaires.

### Déploiement et Livrables
*   **Tâche 19 :** Dockeriser le projet (création du `Dockerfile` pour Spring Boot et du `docker-compose.yml` pour encapsuler l'application, MySQL, et les variables d'environnement).
*   **Tâche 20 :** Préparer la documentation complète de l'API (Swagger, collection Postman ou PDF).
*   **Tâche 21 :** Rédiger le `README` expliquant l'installation, la configuration et le lancement de l'API.




## Info

 **Structure projet**
 
 src/main/java/com/connectin/v2/
├── controller/        ← routes REST
├── service/           ← logique métier
├── repository/        ← interfaces JPA
├── entity/            ← modèles (User, Post, Comment, Like)
├── dto/               ← objets de transfert (request/response)
├── security/          ← config JWT, filtres Spring Security
│   ├── JwtUtil.java
│   ├── JwtAuthFilter.java
│   └── SecurityConfig.java
├── exception/         ← gestion centralisée des erreurs
└── config/            ← config générale (CORS, etc.)



**Copier la database**
cp backend/v2/src/main/resources/application.properties.example \
   backend/v2/src/main/resources/application.properties

<!-- Puis editer avec ses propres infos -->