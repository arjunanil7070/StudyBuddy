# StudyBuddy — Collaborative Student Learning Community

StudyBuddy is an open-source learning community where students can create subject-based study groups, share questions and study tips, and help one another learn. This starter project includes a React frontend and a Spring Boot REST API.

## Features

- Browse a community feed and filter posts by type or study group.
- Create discussion posts, questions, study tips, and challenges.
- Create subject-based study groups.
- Like posts and add replies.
- Search posts by title, content, author, or group.
- Responsive, modern interface for desktop and mobile.
- Spring Data JPA persistence with a file-backed H2 database.

## Tech stack

- Frontend: React 18, Vite, Lucide icons, CSS
- Backend: Java 17, Spring Boot 3, Spring Data JPA
- Database: H2 (file-backed for local development)

## Project structure

```text
studybuddy/
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/studybuddy/
│       │   ├── StudyBuddyApplication.java
│       │   ├── controller/ApiController.java
│       │   ├── model/{Comment,Post,StudyGroup}.java
│       │   └── repository/{Comment,Post,StudyGroup}Repository.java
│       └── resources/application.properties
├── frontend/
│   ├── index.html
│   ├── package.json
│   ├── vite.config.js
│   └── src/{App.jsx,main.jsx,styles.css}
├── .gitignore
├── LICENSE
└── README.md
```

## Requirements

- Java 17 or newer
- Maven 3.6+ (or use your IDE's Maven support)
- Node.js 18.18+ and npm

## Run locally

### 1. Start the backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

The API starts at `http://localhost:8080`. The first run creates the local H2 database and inserts sample study groups and posts.

Useful endpoints:

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/groups` | List study groups |
| POST | `/api/groups` | Create a study group |
| GET | `/api/posts` | List posts |
| POST | `/api/posts` | Create a post |
| POST | `/api/posts/{id}/like` | Like a post |
| GET | `/api/posts/{id}/comments` | List replies |
| POST | `/api/posts/{id}/comments` | Add a reply |

Example request to create a post:

```bash
curl -X POST http://localhost:8080/api/posts   -H "Content-Type: application/json"   -d '{"title":"How do I revise algebra?","content":"Share your best revision tips.","author":"Sam","category":"Question","groupId":null}'
```

### 2. Start the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the local URL printed by Vite (normally `http://localhost:5173`).

The frontend expects the API at `http://localhost:8080/api`. To use a different backend URL, create `frontend/.env`:

```env
VITE_API_URL=http://localhost:8080/api
```

Restart the Vite server after changing the environment file.

## Database

The H2 database is stored in `backend/data/` and persists between restarts. To reset the demo data, stop the backend and delete that directory; the next startup will recreate and seed the database.

The H2 console is available at `http://localhost:8080/h2-console` during local development. Use JDBC URL `jdbc:h2:file:./data/studybuddy`, username `sa`, and a blank password.

## Build for production

```bash
# Backend
cd backend
mvn clean package

# Frontend (in another terminal)
cd frontend
npm run build
```

The frontend production bundle is generated in `frontend/dist/`.

## API notes and next steps

This repository is an educational MVP, not a production-ready social network. It intentionally has no authentication or authorization yet. Before deploying publicly, add secure user accounts, role-based access, input moderation, rate limiting, pagination, stronger validation, database migrations, backups, and privacy controls. Do not use real student personal data in this demo.

Possible community contributions:
- Authentication and student profiles
- File uploads for notes and learning resources
- Group membership and invitations
- Notifications and moderation tools
- Automated tests and PostgreSQL support

## Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/your-feature`.
3. Commit your changes.
4. Push the branch and open a pull request.

Please include a clear description and testing notes with each pull request.

## License

Released under the MIT License. See [LICENSE](LICENSE).
