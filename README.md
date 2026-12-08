
# Knowledge AI – Multi-Tenant RAG Platform

An AI-powered document knowledge assistant that enables
users to upload documents, ask natural language questions,
and receive context-aware responses using Retrieval-Augmented
Generation (RAG).

## Technology Stack

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.9-green)
![Angular](https://img.shields.io/badge/Angular-21-red)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Gemini](https://img.shields.io/badge/Google-Gemini%20AI-purple)
![JWT](https://img.shields.io/badge/Security-JWT-black)

## Project Overview

Knowledge AI is a full-stack AI knowledge management
application designed to simplify document-based
information retrieval.

The platform combines semantic search, vector embeddings,
generative AI, authentication, user-level document isolation,
and administrative management.

This repository presents the project enhancements,
architecture, documentation, and local demonstration.

## Key Features

- User registration and authentication
- JWT-based authentication
- Role-based access control
- Interactive user dashboard
- PDF and TXT document upload
- AI-powered document question answering
- Semantic search using PGVector
- User-level document isolation
- Persistent chat history
- Multiple chat conversations
- Admin dashboard
- User search and account management
- Enable and disable user accounts
- Responsive user interface
- Error handling and input validation

## My Contributions

I extended the existing RAG application with the
following features:

| Module | Enhancement |
|--------|-------------|
| Authentication | Registration, login and logout |
| Security | JWT, BCrypt and role-based authorization |
| Dashboard | User dashboard and navigation |
| Multi-Tenancy | User-specific document retrieval |
| AI Assistant | Persistent chat history |
| Document Upload | File validation and improved UI |
| Administration | User management and statistics |
| Frontend | Responsive interface and navigation |
| Documentation | Architecture, testing and troubleshooting |

## System Architecture

```mermaid
flowchart TD
    U[User] --> A[Angular Frontend]
    A --> B[Spring Boot REST API]
    B --> C[JWT Authentication]
    C --> D[RAG Service]
    D --> E[Embedding Model]
    E --> F[(PostgreSQL and PGVector)]
    D --> G[Google Gemini AI]
    G --> D
    D --> B
    B --> A
    C --> H[User Management]
    C --> I[Chat History]
    H --> F
    I --> F
```

## RAG Workflow

```mermaid
flowchart TD
    A[Upload Document] --> B[Extract Text]
    B --> C[Split into Chunks]
    C --> D[Generate Embeddings]
    D --> E[Store Vectors with Owner Metadata]
    F[User Question] --> G[Semantic Search]
    E --> G
    G --> H[Retrieve User-Specific Context]
    H --> I[Google Gemini AI]
    I --> J[Generate Response]
    J --> K[Display Answer]
```

## Technology Details

| Layer | Technology |
|-------|------------|
| Frontend | Angular, TypeScript, HTML, SCSS |
| UI Framework | Angular Material |
| Backend | Java 25, Spring Boot |
| REST API | Spring MVC |
| AI Framework | Spring AI |
| AI Model | Google Gemini |
| Embeddings | all-MiniLM-L6-v2 |
| Database | PostgreSQL |
| Vector Database | PGVector |
| Authentication | JWT |
| Password Security | BCrypt |
| Containerization | Docker |
| Build Tools | Maven, npm |
| Version Control | Git and GitHub |

## Project Screenshots

### 1. Backend Execution

![Backend](screenshots/01-backend-running.png)

### 2. Frontend Execution

![Frontend](screenshots/02-frontend-running.png)

### 3. Login Page

![Login](screenshots/03-login.png)

### 4. User Dashboard

![Dashboard](screenshots/04-dashboard.png)

### 5. Document Upload

![Upload](screenshots/05-document-upload.png)

### 6. AI Knowledge Assistant

![AI Assistant](screenshots/06-ai-assistant.png)

### 7. Admin Dashboard

![Admin Dashboard](screenshots/07-admin-dashboard.png)

## Real-World Use Cases

- Employee HR policy assistant
- Educational document assistant
- Internal company knowledge management
- Document-based customer support
- Research and information retrieval
- Technical documentation assistant

## Security Features

- JWT-based authentication
- BCrypt password hashing
- Role-based authorization
- Protected REST API endpoints
- User-specific document retrieval
- User-specific chat history
- Disabled account validation
- Environment-based secret configuration

## Testing

The application was demonstrated in a local
development environment.

Testing activities included:

- User authentication
- Document upload
- AI response generation
- Chat history management
- Admin dashboard functionality
- User account management
- Unauthorized admin API access

Refer to the testing documentation for reported
results and pending test cases.

## Documentation

| Document | Description |
|----------|-------------|
| [Commands](docs/COMMANDS.md) | Local execution commands |
| [Architecture](docs/ARCHITECTURE.md) | System design and workflows |
| [Testing](docs/TESTING.md) | Manual testing documentation |
| [Troubleshooting](docs/TROUBLESHOOTING.md) | Common errors and solutions |

## Project Status

- Local application development: Completed
- Local demonstration: Completed
- Project documentation: Completed
- Production deployment: Not implemented
- Full security audit: Pending

## Current Limitations

- Supports PDF and TXT documents.
- Scanned PDF OCR is not supported.
- Requires an active Gemini API configuration.
- Multi-tenancy is implemented at the user level.
- Saved chat history does not provide full
  conversational memory.
- Production scalability and security have not
  been independently validated.

## Future Enhancements

- DOCX document support
- Organization-level multi-tenancy
- Document management and deletion
- Source citations in AI responses
- Conversational memory
- Cloud deployment
- Automated integration testing
- CI/CD pipeline

## Original Project Attribution

This project extends the Angular Spring RAG application
by Loiane Groner.

Original repository:

https://github.com/loiane/angular-spring-rag

The original application provided the foundation for
document ingestion, vector search, and AI integration.

My contributions focus on authentication, user-level
document isolation, chat history, administration,
interface improvements, and documentation.

This repository is a portfolio demonstration.
It does not redistribute the original application
source code.

## Developer

**Pooja Avhad**

Final Year Computer Engineering Student

Java Full Stack Developer | Spring Boot | Angular |
SQL | AI Application Development

GitHub: https://github.com/pooja-avhad

---

Knowledge AI – Multi-Tenant RAG Platform
