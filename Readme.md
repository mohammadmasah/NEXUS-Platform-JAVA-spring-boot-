# Connect'In v2

Migration du back-end de l'application Connect'In vers Java Spring Boot.

## Presentation

Connect'In est un reseau social d'entreprise permettant aux collaborateurs de publier du contenu, commenter, liker et interagir en temps reel. Ce depot contient la version v2 du back-end, entierement reecrite en Java Spring Boot, compatible avec le front-end React existant.

## Stack technique

| Couche | Technologie |
|--------|-------------|
| Back-end | Java 25 + Spring Boot 3.5 |
| Front-end | React 19 + Tailwind CSS + Vite |
| Base de donnees | MySQL 8.4 |
| Authentification | JWT (JJWT 0.12.6) |
| ORM | Spring Data JPA + Hibernate |
| Securite | Spring Security 6 |
| Deploiement | Docker + Docker Compose |
| Documentation API | Swagger / SpringDoc OpenAPI |

## Fonctionnalites

- Inscription et authentification par token JWT
- Consultation et modification du profil utilisateur
- Changement de mot de passe
- Suppression de compte avec choix d'anonymisation ou suppression totale
- Creation, modification et suppression de publications (texte + image)
- Flux d'actualites avec pagination
- Systeme de likes (un seul like par utilisateur par post)
- Gestion des commentaires (ajout, modification, suppression)
- Suppression en cascade des commentaires lors de la suppression d'un post
- Serveur de fichiers statiques pour les images uploadees

## Prerequis

- Docker et Docker Compose installes
- Git

## Installation et lancement

### 1. Cloner le depot

```bash
git clone https://github.com/Dawid-Wieclaw/Connectin-v2.git
```

### 2. Configurer les variables d'environnement

Copier le fichier exemple et remplir les valeurs :

```bash
cp .env.example .env
```

Editer le fichier `.env` :

```env
DB_PASSWORD=votre_mot_de_passe_mysql
JWT_SECRET=votre_cle_secrete_jwt_longue
```

Pour generer une cle JWT securisee :

```bash
openssl rand -base64 64
```

### 3. Configurer le back-end

Copier le fichier de configuration exemple :

```bash
cp backend/v2/src/main/resources/application.properties.example \
   backend/v2/src/main/resources/application.properties
```

Editer `application.properties` avec vos valeurs locales si vous lancez sans Docker.

### 4. Lancer avec Docker

```bash
docker compose up --build
```

L'ensemble de l'environnement demarre automatiquement :

- MySQL sur le port `3306`
- Back-end Spring Boot sur le port `8080`
- Front-end React sur le port `5173`

### 5. Acceder a l'application

| Service | URL |
|---------|-----|
| Front-end | http://localhost:5173 |
| API back-end | http://localhost:8080 |
| Documentation Swagger | http://localhost:8080/swagger-ui/index.html |


## Architecture du back-end

```
src/main/java/com/connectin/v2/
├── controller/       Routes REST (Auth, Post, Comment, Like, User)
├── service/          Logique metier
├── repository/       Interfaces Spring Data JPA
├── entity/           Entites JPA (User, Post, Comment, Like)
├── dto/              Objets de transfert (Request / Response)
├── security/         JWT (JwtUtil, JwtAuthFilter, SecurityConfig)
└── config/           Configuration Web (CORS, ressources statiques)
```