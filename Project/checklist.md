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

## Checklist

### 1. Initialisation & Infrastructure
- [ ] Générer le projet de base et configurer le `pom.xml` / `build.gradle` (Java 25+).
- [ ] Mettre en place l'architecture en couches de l'application.
- [ ] Connecter l'application Spring Boot à la base de données MySQL.
- [ ] Produire le diagramme conceptuel et physique de la base de données (livrable).

### 2. Sécurité & Authentification
- [ ] Configurer les filtres Spring Security.
- [ ] Implémenter l'utilitaire de génération, signature, et validation des tokens JWT.
- [ ] Protéger les routes nécessitant une authentification et valider les autorisations (ressources dédiées au propriétaire de la ressource).

### 3. API - Utilisateurs
- [ ] Route : Inscription
- [ ] Route : Connexion (Authentification)
- [ ] Route : Consultation d'un profil
- [ ] Route : Modification du profil
- [ ] Route : Changement de mot de passe
- [ ] Route : Suppression de compte (anonymisation contextuelle & suppression données sensibles/likes)

### 4. API - Publications
- [ ] Route : Création de publication (Gérer upload/enregistrement image)
- [ ] Route : Modification d'une publication
- [ ] Route : Suppression d'une publication (et ses commentaires liés)
- [ ] Route : Flux des publications
- [ ] Route : Liker/Unliker une publication

### 5. API - Commentaires
- [ ] Route : Ajouter un commentaire
- [ ] Route : Modifier un commentaire
- [ ] Route : Supprimer un commentaire

### 6. Validation Front-end
- [ ] Vérifier que le format JSON final des routes correspond strictement à ce que le front-end attend.
- [ ] S'assurer que le système autorise des réponses sans rechargement de page.

### 7. DevOps & Conteneurisation
- [ ] Créer le `Dockerfile` de l'API.
- [ ] Éditer le `docker-compose.yml` incluant la gestion MySQL et API.
- [ ] Valider que la commande `docker compose up --build` démarre un environnement 100% fonctionnel et prêt pour le front-end.

### 8. Finalisation Livrables
- [ ] Réviser le code source du projet.
- [ ] Rédiger et ajouter le `README` (instructions complètes).
- [ ] Préparer et dumper la documentation de l'API.
- [ ] Bonus (Optionnel) : Tests unitaires, optimisation d'images, mise en cache.
