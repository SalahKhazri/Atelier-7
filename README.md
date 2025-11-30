# GestionEmployer — Backend & Frontend

**Résumé**
Projet de gestion d'employés avec une API Spring Boot (backend) et une application Angular (frontend). L'API expose des endpoints REST sous `/api/employees`. La sécurité est configurée en HTTP Basic (Spring Security). Le frontend Angular consomme l'API et propose les pages : Login, Liste des employés, Ajouter, Modifier, Détails, Supprimer. Le frontend utilise Bootstrap pour l'UI.

---

## Table des matières
- À propos
- Structure du projet
- Prérequis
- Lancer le backend (Spring Boot)
- Lancer le frontend (Angular)
- Authentification
- API (endpoints)
- Débogage & problèmes courants
- Docker (optionnel)
- Tests
- Contribuer
- Licence

---

## À propos
Ce repo contient deux parties principales :

- `GestionEmployer/` — backend Java Spring Boot (Maven)
- `Frontend/` — frontend Angular (TypeScript)

Le frontend suppose que l'API est disponible sous le même hôte (même origine) ou que le backend autorise le CORS (le controller peut utiliser `@CrossOrigin("*")`).

---

## Structure du projet (extrait)

- Frontend/
	- src/
		- app/
			- auth/ (login)
			- pages/employees/ (list, add, edit, details)
			- services/ (auth.service, employee.service, interceptor, guard)
		- index.html
	- package.json
- GestionEmployer/
	- src/main/java/ma/fstt/gestionemployer/
		- Controller/EmployerController.java
		- Security/SecurityConfig.java
		- Service/, Repository/, Entitie/
	- pom.xml
	- mvnw, mvnw.cmd

---

## Prérequis

- Java 17+ (ou version compatible avec le backend)
- Maven (le wrapper `mvnw` est fourni — tu peux utiliser `./mvnw`)
- Node.js 18+ et npm
- Angular CLI (optionnel pour développement local)
- Docker & Docker Compose (optionnel)

---

## Lancer le backend (développement)

Ouvre un terminal PowerShell dans le dossier `GestionEmployer` :

```powershell
cd "c:\Users\Lenovo\Documents\LSI S3\JEE et Spring\Atelier 7\Atelier7\GestionEmployer"
.\mvnw spring-boot:run
```

Par défaut Spring Boot démarre sur le port `8080` (vérifie `src/main/resources/application.properties` pour override).

Si tu préfères construire un jar et exécuter :

```powershell
.\mvnw clean package
java -jar target/<nom-du-jar>.jar
```

---

## Lancer le frontend (développement)

Ouvre un terminal PowerShell dans le dossier `Frontend` :

```powershell
cd "c:\Users\Lenovo\Documents\LSI S3\JEE et Spring\Atelier 7\Atelier7\Frontend"
npm install
npm start
```

- Le projet Angular démarre en mode dev server (par défaut sur `http://localhost:4200`).
- Le fichier `src/index.html` inclut Bootstrap CDN pour l'UI.
- Le frontend utilise un interceptor HTTP qui ajoute l'entête `Authorization` (Basic) pour les requêtes protégées.

---

## Authentification

Le backend est sécurisé en HTTP Basic (voir `SecurityConfig.java`). Le frontend implémente une authentification minimaliste basée sur Basic : il stocke un token base64(username:password) dans `localStorage` et l'attache via un interceptor.

Exemple de requête curl (avec Basic auth) :

```bash
curl -u <username>:<password> http://localhost:9090/api/employees
# ou explicitement :
curl -H "Authorization: Basic $(echo -n 'user:pass' | base64)" http://localhost:9090/api/employees
```

Remarques :
- Si le backend n'a pas d'utilisateur de test configuré, ajoute un utilisateur en mémoire dans `SecurityConfig` ou configure un provider d'utilisateurs.
- Pour tests rapides, tu peux temporairement désactiver la sécurité ou ajouter une configuration in-memory.

---

## API — Endpoints principaux (résumé)

Ces routes sont exposées par `EmployerController` (vérifie le code pour les détails exacts) :

- GET /api/employees — liste tous les employés
- GET /api/employees/{id} — récupère un employé par id
- POST /api/employees — crée un nouvel employé (body : JSON)
- PUT /api/employees/{id} — met à jour un employé
- DELETE /api/employees/{id} — supprime un employé

Usage typique (curl) :

```bash
# lister
curl -u user:pass http://localhost:9090/api/employees

# créer
curl -u user:pass -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Doe","email":"john@ex.com"}' http://localhost:9090/api/employees
```

---

## UI & Frontend notes

- Les composants principaux (login, employees list, add, edit, details) ont été stylés avec Bootstrap (CDN).
- Le `AuthService` gère login/logout et stocke le token en `localStorage`.
- `EmployeeService` fournit les méthodes CRUD via `HttpClient`.
- `AuthGuard` protège les routes `employees` et redirige vers `/login` si non authentifié.
- Si tu veux intégrer Bootstrap via npm (au lieu du CDN), fais :
	```powershell
	npm install bootstrap
	```
	puis importe dans `src/styles.css` :
	```css
	@import "~bootstrap/dist/css/bootstrap.min.css";
	```

---

## Docker (optionnel)

Exemples simples :

- Dockerfile backend (place dans `GestionEmployer/`) :

	```dockerfile
	FROM eclipse-temurin:17-jdk-jammy
	WORKDIR /app
	COPY . .
	RUN ./mvnw -DskipTests clean package
	EXPOSE 9090
	CMD ["java","-jar","target/gestion-employer-0.0.1-SNAPSHOT.jar"]
	```

- Dockerfile frontend (place dans `Frontend/`) :

	```dockerfile
	FROM node:18 AS build
	WORKDIR /app
	COPY package*.json ./
	RUN npm install
	COPY . .
	RUN npm run build -- --outputPath=dist

	FROM nginx:alpine
	COPY --from=build /app/dist /usr/share/nginx/html
	EXPOSE 80
	CMD ["nginx", "-g", "daemon off;"]
	```

- docker-compose.yml (racine) — exemple basique :

	```yaml
	version: "3.8"
	services:
		backend:
			build: ./GestionEmployer
			ports:
				- "9090:9090"
		frontend:
			build: ./Frontend
			ports:
				- "4200:80"
	```

Adapte les chemins et les noms de jar / builds selon le projet.

---

## Tests

- Backend : tests unitaires dans `GestionEmployer/src/test` (Maven) :
	```powershell
	cd GestionEmployer
	.\mvnw test
	```
- Frontend : si des specs existent, lancer :
	```powershell
	cd Frontend
	npm test
	```

---

## Dépannage / problèmes courants

- Erreurs Angular NG5002 (template parse errors) : souvent dues à un template HTML mal formé (balises manquantes). Vérifie `src/app/app.component.html` et les templates des composants.
- Erreurs TS (duplicate identifier) : peut provenir de définitions dupliquées ; vérifier les fichiers modifiés récemment (`auth.service.ts`).
- CORS : si le frontend est servi depuis un port différent, assure-toi que le backend permet les requêtes depuis l'origine (le controller a `@CrossOrigin("*")`, mais si la configuration centrale de sécurité restreint l'accès, adapte `SecurityConfig`).
- Authentification : si login échoue, vérifie les users configurés dans Spring Security (ou logs).

---

## Contribuer

- Forker/brancher depuis le repo principal.
- Respecter la structure existante et ajouter des tests pour les nouvelles fonctionnalités.
- Ouvrir une PR avec description claire.

---

## Auteur / Contact
- Repo maintenu localement par l'auteur du projet. Ajoute ici ton nom et email si nécessaire.

---

Si tu veux, je peux aussi :
- ajouter ce fichier `README.md` directement dans le repo (fait),
- traduire en anglais,
- ou générer les Dockerfile/docker-compose adaptés au projet.

