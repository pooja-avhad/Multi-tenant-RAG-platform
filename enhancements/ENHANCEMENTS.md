
# Knowledge AI – Project Enhancements

## 1. Introduction

Knowledge AI extends an existing Angular and Spring AI
RAG application with additional full-stack features,
security mechanisms, user management, and an improved
user experience.

## 2. Original Application vs Enhanced Application

| Module | Original Application | Enhanced Application |
|--------|----------------------|----------------------|
| Authentication | Basic application access | Registration and JWT login |
| Dashboard | Chat and upload interface | Dedicated user dashboard |
| Document Upload | Basic document ingestion | Improved validation and UI |
| AI Assistant | Document question answering | User-specific retrieval |
| Multi-Tenancy | Shared retrieval | User-level document isolation |
| Chat History | Basic chat interface | Persistent conversations |
| Administration | Not available | Dedicated admin dashboard |
| Security | Basic configuration | Role-based access control |
| User Interface | Basic navigation | Responsive sidebar and dashboard |

## 3. Authentication and Authorization

### Implemented Features

- User registration
- User login and logout
- JWT token generation
- BCrypt password hashing
- Authentication interceptor
- Protected frontend routes
- Backend authorization
- USER and ADMIN roles
- Disabled account validation

### Benefits

- Improved application security
- Controlled access to protected resources
- Secure password storage
- Separation of user and administrator privileges

## 4. User Dashboard

### Implemented Features

- Personalized dashboard
- User information display
- Navigation sidebar
- AI assistant navigation
- Document upload navigation
- Role-specific administration menu

### Benefits

- Improved user experience
- Simplified application navigation
- Centralized access to application features

## 5. Document Upload Enhancement

### Implemented Features

- PDF and TXT file support
- Maximum file size validation of 10 MB
- Empty file validation
- File format validation
- Upload progress indication
- Success and error notifications

### Benefits

- Improved document upload experience
- Prevention of unsupported file uploads
- Better input validation

## 6. User-Level Multi-Tenancy

### Implemented Features

- Unique document identifiers
- Document owner metadata
- User-specific vector search
- Authenticated user identification
- Owner-based retrieval filtering

### Working Process

1. User logs into the application.
2. User uploads a document.
3. Document text is extracted and split into chunks.
4. Embeddings are generated.
5. Document vectors are stored with owner metadata.
6. User submits a question.
7. Relevant chunks belonging to that user are retrieved.
8. Gemini generates an answer using retrieved context.

### Benefits

- Separation of user documents
- Improved data privacy
- Personalized AI responses
- Reduced cross-user information exposure

Multi-tenancy is implemented at the individual user level,
not at the organization level.

## 7. AI Assistant and Chat History

### Implemented Features

- AI-powered document question answering
- Persistent chat history
- Multiple chat conversations
- Create new conversation
- Open previous conversation
- Delete conversation
- User-specific history retrieval
- Markdown response rendering

### Benefits

- Improved user productivity
- Access to previous questions and answers
- Organized conversation management

Stored chat history does not currently provide full
conversational memory to the AI model.

## 8. Admin Dashboard

### Implemented Features

- Total registered users
- Enabled and disabled user counts
- Administrator count
- Normal user count
- Total uploaded document count
- Total chat record count
- User search
- Enable and disable user accounts
- Protected administration endpoints

### Benefits

- Centralized user management
- Improved administrative control
- Application usage visibility
- Restricted access to administrative operations

## 9. Database Enhancements

### Database Technology

- PostgreSQL
- PGVector
- Spring Data JPA

### Main Data Storage

| Table | Purpose |
|-------|---------|
| users | User accounts and roles |
| chat_history | Saved questions and answers |
| vector_store | Document embeddings and metadata |

## 10. User Interface Improvements

- Professional login page
- Registration page
- User dashboard
- Navigation sidebar
- Improved AI assistant interface
- Document upload interface
- Administration dashboard
- Loading indicators
- Error and success messages
- Responsive layouts

## 11. Error Handling Improvements

- Invalid login credential handling
- Authentication request timeout
- Login loading state reset
- Unsupported file validation
- Backend connection error messages
- Unauthorized access handling
- AI response error handling

## 12. Documentation Contributions

The following project documentation was prepared:

- Professional README
- Application execution commands
- System architecture
- Manual testing documentation
- Troubleshooting guide
- Project enhancements documentation
- Local demonstration screenshots

## 13. Demonstration Scenario

### Employee HR Policy Assistant

1. Register and log into the application.
2. Upload a sample HR policy document.
3. Open the AI assistant.
4. Ask a question about annual paid leave.
5. Retrieve relevant document information.
6. Generate a context-based answer.
7. Save the conversation in chat history.

Example question:

How many annual paid leaves are employees entitled to?

Example answer from the sample document:

Employees are entitled to 18 annual paid leaves.

The demonstration uses fictional HR policy information.

## 14. Skills Demonstrated

- Core Java
- Spring Boot
- Spring Security
- REST API Development
- Angular
- TypeScript
- PostgreSQL
- Vector Database Integration
- JWT Authentication
- Retrieval-Augmented Generation
- Google Gemini Integration
- Docker
- Git and GitHub
- Software Testing
- Technical Documentation

## 15. Current Project Limitations

- Local development deployment only.
- Organization-level multi-tenancy is not implemented.
- DOCX and scanned PDF OCR are not supported.
- Production scalability is not validated.
- Complete automated testing is pending.
- Independent security auditing is pending.

## 16. Original Project Attribution

Original application: Angular Spring RAG

Original developer: Loiane Groner

Original repository:
https://github.com/loiane/angular-spring-rag

The original application provided the RAG foundation.

The enhancements described in this document were
implemented as part of a student learning and
portfolio project.

This portfolio does not redistribute the original
application source code.

## Developer

Pooja Avhad

Final Year Computer Engineering Student

Java Full Stack Developer

Knowledge AI – Multi-Tenant RAG Platform
