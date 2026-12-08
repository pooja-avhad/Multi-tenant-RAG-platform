
# Knowledge AI – Troubleshooting Guide

## 1. Overview

This document provides solutions for common issues
encountered while running the Knowledge AI platform
in a Windows development environment.

## 2. Docker Desktop Issues

### Problem

Docker command not found or Docker Engine is not running.

### Solution

- Install Docker Desktop.
- Restart the computer if required.
- Open Docker Desktop.
- Wait until the Docker Engine starts.

Verify Docker:

```bash
docker --version
docker ps
```

## 3. PostgreSQL Database Connection Error

### Problem

Spring Boot cannot connect to PostgreSQL.

### Solution

Open Git Bash:

```bash
cd ~/Downloads/angular-spring-rag-main/angular-spring-rag-main/spring-rag
docker compose up -d
docker ps
```

Verify the following:

- Container: spring-rag-pgvector-1
- Database: PostgreSQL
- Port: 5432
- Container status: Running / Healthy

Check database logs if required:

```bash
docker logs spring-rag-pgvector-1 --tail 50
```

## 4. Gemini API Key Error

### Problem

AI response generation fails because the API key
is missing, invalid or expired.

### Solution

Visit Google AI Studio:

https://aistudio.google.com/apikey

In PowerShell, type the following command without
pressing Enter:

```powershell
$env:GENAI_API_KEY = (Get-Clipboard -Raw).Trim()
```

Copy the actual API key from Google AI Studio.

Return to PowerShell and press Enter.

Verify the configured value length:

```powershell
$env:GENAI_API_KEY.Length
```

A nonzero length confirms that a value is configured,
but does not guarantee API key validity.

Restart the backend in the same PowerShell terminal.

Never print or publish the actual API key.

## 5. Gemini Model Errors

### HTTP 404

Possible cause:

- Incorrect model name.
- Model unavailable or discontinued.

Check the configured model in application.properties.

The model used during local testing was:

```properties
spring.ai.google.genai.chat.options.model=gemini-3.5-flash
```

Model availability may change. Verify supported models
before changing the configuration.

### HTTP 429

Possible cause:

- API rate limit exceeded.
- API quota exhausted.

Solution:

- Check Gemini API quota.
- Wait before retrying.
- Avoid repeated unnecessary requests.

### HTTP 503

Possible cause:

- Gemini service temporarily unavailable.
- Model service overloaded.

Solution:

- Wait and retry.
- Check model availability.
- Review backend logs.

## 6. JWT Secret Configuration Error

### Problem

Spring Boot fails to start because JWT_SECRET
is missing or invalid.

### Solution

Run in backend PowerShell:

```powershell
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
$rng.Dispose()
```

Verify:

```powershell
$env:JWT_SECRET.Length
```

Expected output:

```text
44
```

Start the backend:

```powershell
.\mvnw.cmd spring-boot:run
```

A newly generated secret invalidates previously
issued JWT tokens. Log in again.

## 7. Backend Startup Error

### Problem

Spring Boot application does not start.

### Solution

Check Java:

```powershell
java -version
```

Check the following:

- Java 25 is available.
- Docker Desktop is running.
- PostgreSQL is healthy.
- Gemini API Key is configured.
- JWT Secret is configured.
- Port 8080 is available.

Start the backend:

```powershell
.\mvnw.cmd spring-boot:run
```

Expected output:

```text
Tomcat started on port 8080
Started SpringRagApplication
```

## 8. Angular Frontend Error

### Problem

Angular fails to compile or start.

### Solution

Open Git Bash:

```bash
cd ~/Downloads/angular-spring-rag-main/angular-spring-rag-main/angular-rag
```

Check Node.js and npm:

```bash
node -v
npm -v
```

Install dependencies if required:

```bash
npm install
```

Start Angular:

```bash
npm start
```

Expected URL:

http://localhost:4200

Use a Node.js version compatible with Angular 21.

## 9. Port Already in Use

### Problem

Port 4200, 8080 or 5432 is already occupied.

### Solution

Check the ports using PowerShell:

```powershell
netstat -ano | findstr :4200
netstat -ano | findstr :8080
netstat -ano | findstr :5432
```

Identify the process using the port.

Stop the previous application instance using Ctrl + C
in its terminal when possible.

Do not terminate unknown system processes.

## 10. Login Error

### Problem

User cannot log in.

### Possible Causes

- Incorrect email or password.
- Account is disabled.
- Backend is not running.
- Authentication token has expired.
- JWT secret changed after restart.

### Solution

- Verify backend availability.
- Verify login credentials.
- Log out and log in again.
- Contact the administrator if the account is disabled.

## 11. Login Loading Indicator Issue

### Problem

The login button remains in the loading state
after invalid credentials.

### Resolution Implemented

- RxJS finalize handling.
- Request timeout handling.
- Angular change detection updates.
- Improved error messages.
- Loading state reset.

Status: Fixed and retested locally.

## 12. Document Upload Error

### Possible Causes

- Unsupported file format.
- Empty document.
- File size exceeds 10 MB.
- Backend or database unavailable.
- PDF does not contain extractable text.

### Solution

- Use PDF or TXT documents.
- Ensure the file contains readable text.
- Keep the file within the supported size limit.
- Verify backend and database connectivity.

Scanned PDF documents requiring OCR are not
currently supported.

## 13. AI Cannot Find Document Information

### Problem

The AI assistant returns a message indicating
that relevant information is unavailable.

### Solution

- Verify that the document was uploaded successfully.
- Ask a question related to the document.
- Ensure the document contains the requested information.
- Verify that the current user owns the document.

Documents uploaded by another user are intentionally
excluded from retrieval.

## 14. PGVector Dimension Error

### Problem

The embedding dimension does not match the vector store.

### Expected Configuration

```properties
spring.ai.vectorstore.pgvector.dimensions=384
```

The application uses the all-MiniLM-L6-v2
local embedding model.

Verify that the embedding model and vector database
use matching dimensions.

Do not delete the vector_store table without a backup
and an intentional data migration or reset plan.

## 15. HTTP Authentication and Authorization Errors

| Status Code | Meaning | Suggested Action |
|-------------|---------|------------------|
| 400 | Bad Request | Verify request data |
| 401 | Unauthorized | Log in again |
| 403 | Forbidden | Verify user role |
| 404 | Not Found | Verify endpoint or resource |
| 409 | Conflict | Check duplicate registration |
| 500 | Internal Server Error | Review backend logs |
| 503 | Service Unavailable | Check dependent services |

A normal user receiving HTTP 403 when accessing
an admin API is expected security behavior.

## 16. Restart Application Safely

1. Stop Angular using Ctrl + C.
2. Stop Spring Boot using Ctrl + C.
3. Verify Docker Desktop is running.
4. Verify PostgreSQL container status.
5. Configure Gemini API Key.
6. Configure JWT Secret.
7. Start Spring Boot.
8. Start Angular.
9. Open http://localhost:4200.
10. Log in again.

Refer to COMMANDS.md for complete startup commands.

## 17. Important Security Precautions

- Never commit API keys or JWT secrets.
- Never publish actual passwords.
- Never upload private documents to GitHub.
- Review terminal logs and screenshots before sharing.
- Do not delete database volumes unnecessarily.
- Rotate exposed API keys immediately.
- Verify the original project license before publishing.

## 18. Useful Commands

| Command | Purpose |
|---------|---------|
| docker ps | Check running containers |
| docker compose up -d | Start database |
| docker compose stop | Stop database |
| java -version | Check Java |
| node -v | Check Node.js |
| npm -v | Check npm |
| npm install | Install dependencies |
| npm start | Start Angular |
| .\mvnw.cmd spring-boot:run | Start backend in PowerShell |
| git status | Check repository changes |

## Developer

Pooja Avhad

Knowledge AI – Multi-Tenant RAG Platform
