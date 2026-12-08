
# Knowledge AI – System Architecture

## 1. Architecture Overview

Knowledge AI is a full-stack Retrieval-Augmented Generation
(RAG) application built using Angular, Spring Boot,
Spring AI, PostgreSQL, PGVector and Google Gemini.

The application follows a layered client-server architecture
with authentication, authorization, document retrieval,
chat history and administrative services.

## 2. High-Level System Architecture

```mermaid
flowchart TD
    A[Normal User] --> C[Angular Frontend]
    B[Administrator] --> C
    C --> D[Spring Boot REST API]
    D --> E[Spring Security and JWT]
    E --> F[Authentication Service]
    E --> G[RAG Service]
    E --> H[Chat History Service]
    E --> I[Admin Service]
    F --> J[(PostgreSQL)]
    H --> J
    I --> J
    G --> K[Local Embedding Model]
    K --> L[(PGVector)]
    L --> G
    G --> M[Google Gemini AI]
    M --> G
    G --> C
```

## 3. Frontend Architecture

Technology: Angular 21, TypeScript, Angular Material and SCSS.

### Components

- Login Component
- Registration Component
- Dashboard Component
- Document Upload Component
- AI Chat Component
- Admin Dashboard Component

### Services and Security

- Chat Service
- Admin Service
- JWT HTTP Interceptor
- Authentication Guard
- Admin Guard
- Session Storage
- Angular Routing

The frontend communicates with the backend using REST APIs.

Frontend Port: 4200

## 4. Backend Architecture

Technology: Java 25, Spring Boot and Spring AI.

```mermaid
flowchart TD
    A[REST API Request] --> B[Spring Security]
    B --> C[Controller Layer]
    C --> D[Service Layer]
    D --> E[Repository Layer]
    E --> F[(PostgreSQL)]
    D --> G[Spring AI]
    G --> H[PGVector]
    G --> I[Google Gemini]
```

### Controller Layer

- AuthController
- DocumentController
- ChatHistoryController
- AdminController

### Service Layer

- AuthService
- RagService
- ChatHistoryService
- AdminService

### Repository Layer

- UserRepository
- ChatHistoryRepository

### Security Layer

- SecurityConfiguration
- JwtConfiguration
- BCrypt Password Encoder
- Role-Based Authorization

Backend Port: 8080

## 5. RAG Architecture

Retrieval-Augmented Generation combines document retrieval
with AI-generated responses.

### Document Ingestion Pipeline

```mermaid
flowchart TD
    A[PDF or TXT Document] --> B[Document Upload API]
    B --> C[Text Extraction]
    C --> D[Text Cleaning]
    D --> E[Text Chunking]
    E --> F[Local Embedding Model]
    F --> G[384-Dimensional Embeddings]
    G --> H[Add Owner and Document Metadata]
    H --> I[(PGVector Store)]
```

### Question Answering Pipeline

```mermaid
flowchart TD
    A[User Question] --> B[JWT Authentication]
    B --> C[Identify Document Owner]
    C --> D[Generate Query Embedding]
    D --> E[Owner-Filtered Similarity Search]
    E --> F[Retrieve Relevant Document Chunks]
    F --> G[Build Context-Based Prompt]
    G --> H[Google Gemini AI]
    H --> I[Generate Answer]
    I --> J[Save Chat History]
    J --> K[Display Response]
```

## 6. Authentication Architecture

```mermaid
sequenceDiagram
    participant U as User
    participant A as Angular
    participant S as Spring Boot
    participant D as PostgreSQL

    U->>A: Enter Login Credentials
    A->>S: POST /api/auth/login
    S->>D: Find User
    D-->>S: User Details
    S->>S: Verify Password and Account Status
    S->>S: Generate JWT Token
    S-->>A: JWT and User Details
    A->>A: Store Session Information
    A->>S: Authenticated API Request
    S->>S: Validate JWT and User Status
    S-->>A: Authorized Response
```

### Authentication Features

- User registration
- BCrypt password hashing
- JWT token generation
- JWT token validation
- Token expiration
- Disabled account restrictions
- Role-based access control

## 7. Database Architecture

Database: PostgreSQL 16

Vector Extension: PGVector

Database Port: 5432

### Users Table

| Field | Description |
|-------|-------------|
| id | Unique user identifier |
| name | User name |
| email | Unique email address |
| password | BCrypt password hash |
| role | USER or ADMIN |
| enabled | Account status |
| created_at | Account creation timestamp |

### Chat History Table

| Field | Description |
|-------|-------------|
| id | Unique chat record identifier |
| owner_id | User identifier |
| conversation_id | Conversation identifier |
| question | User question |
| answer | AI-generated response |
| created_at | Record creation timestamp |

### Vector Store

| Field | Description |
|-------|-------------|
| id | Unique chunk identifier |
| content | Document text chunk |
| metadata | Owner and document information |
| embedding | 384-dimensional vector |

Document metadata includes:

- ownerId
- documentId
- filename

### Logical Database Relationships

```mermaid
erDiagram
    USERS ||--o{ CHAT_HISTORY : owns
    USERS ||--o{ VECTOR_STORE : owns

    USERS {
        bigint id PK
        string name
        string email
        string password
        string role
        boolean enabled
        timestamp created_at
    }

    CHAT_HISTORY {
        bigint id PK
        bigint owner_id
        uuid conversation_id
        text question
        text answer
        timestamp created_at
    }

    VECTOR_STORE {
        uuid id PK
        text content
        json metadata
        vector embedding
    }
```

These relationships represent logical ownership.
Vector ownership is maintained through metadata rather
than a direct relational foreign key.

## 8. Multi-Tenancy Architecture

The application implements user-level data isolation.

```mermaid
flowchart TD
    A[Knowledge AI Platform] --> B[User A]
    A --> C[User B]
    B --> D[User A Documents]
    B --> E[User A Chat History]
    C --> F[User B Documents]
    C --> G[User B Chat History]
```

### Isolation Mechanism

1. Every authenticated user has a unique identifier.
2. Uploaded document chunks contain owner metadata.
3. Similarity searches are filtered by authenticated owner.
4. Chat history operations are scoped to the current user.
5. Admin APIs require the ADMIN role.

This architecture uses a shared database with logical
user-level isolation.

Organization-level multi-tenancy is a future enhancement.

## 9. Admin Architecture

The administrator can access:

- Total registered users
- Enabled and disabled users
- Total administrators
- Total normal users
- Total uploaded documents
- Total chat records
- User search
- Account enable and disable operations

Administrative endpoints are protected by backend
role-based authorization.

## 10. Deployment Architecture

```mermaid
flowchart TD
    A[Chrome Browser] --> B[Angular Development Server]
    B --> C[Spring Boot Application]
    C --> D[Docker Container]
    D --> E[(PostgreSQL and PGVector)]
    C --> F[Google Gemini Cloud API]
```

| Component | Port |
|-----------|------|
| Angular Frontend | 4200 |
| Spring Boot Backend | 8080 |
| PostgreSQL Database | 5432 |

The current application runs in a local development
environment.

## 11. Security Considerations

- Passwords are stored as BCrypt hashes.
- JWT secrets are configured using environment variables.
- Gemini API keys are not hardcoded.
- Administrative APIs require the ADMIN role.
- Document retrieval uses authenticated owner filtering.
- Chat history operations are user-specific.
- Disabled accounts are restricted from authenticated access.

Retrieved document context is sent to Google Gemini.
Sensitive or confidential documents should not be uploaded
without appropriate data-handling authorization.

## 12. Current Limitations

- Local development deployment.
- User-level rather than organization-level multi-tenancy.
- PDF and TXT document support.
- External Gemini API dependency.
- No OCR support for scanned documents.
- Saved chat history does not imply conversational AI memory.
- Comprehensive production security testing is pending.

## 13. Future Enhancements

- Organization-level multi-tenancy
- Cloud deployment
- Advanced document management
- DOCX and OCR support
- Automated security and integration testing
- CI/CD pipeline
- Production monitoring

## Developer

Pooja Avhad

Knowledge AI – Multi-Tenant RAG Platform
