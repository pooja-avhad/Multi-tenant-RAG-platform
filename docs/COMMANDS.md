
# Knowledge AI – Complete Startup Commands

This document provides step-by-step instructions for starting
the Knowledge AI application on Windows.

## 1. Start Docker Desktop

Open Docker Desktop and wait until the Docker Engine is running.

Open Git Bash and check Docker:

```bash
docker --version
docker ps
```

## 2. Start PostgreSQL Database

Open Git Bash:

```bash
cd ~/Downloads/angular-spring-rag-main/angular-spring-rag-main/spring-rag
docker compose up -d
docker ps
```

Expected database configuration:

- Container: spring-rag-pgvector-1
- Image: pgvector/pgvector:pg16
- Port: 5432
- Status: Running / Healthy

## 3. Open Backend PowerShell

Open a new PowerShell terminal.

```powershell
cd "$HOME\Downloads\angular-spring-rag-main\angular-spring-rag-main\spring-rag"
```

Check Java:

```powershell
java -version
```

## 4. Configure Gemini API Key

Open Google AI Studio:

https://aistudio.google.com/apikey

Type the following command in PowerShell without pressing Enter:

```powershell
$env:GENAI_API_KEY = (Get-Clipboard -Raw).Trim()
```

Copy your actual Gemini API Key from Google AI Studio.

Return to PowerShell and press Enter.

Verify that the key is configured without displaying it:

```powershell
$env:GENAI_API_KEY.Length
```

A nonzero length indicates that a value is configured.
It does not confirm that the API key is valid.

Never display or commit the actual API key.

## 5. Configure JWT Secret

Run the following commands in the same PowerShell terminal:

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

Generating a new JWT secret invalidates previously issued tokens.
Log in again after restarting the application.

## 6. Start Spring Boot Backend

Run in the same PowerShell terminal:

```powershell
.\mvnw.cmd spring-boot:run
```

Expected output:

```text
Tomcat started on port 8080
Started SpringRagApplication
```

Backend URL:

http://localhost:8080

Keep this terminal running.

## 7. Start Angular Frontend

Open a separate Git Bash terminal.

```bash
cd ~/Downloads/angular-spring-rag-main/angular-spring-rag-main/angular-rag
```

Install dependencies on the first setup or when required:

```bash
npm install
```

Start Angular:

```bash
npm start
```

Expected output:

```text
Application bundle generation complete.
Watch mode enabled.
Local: http://localhost:4200/
```

Keep this terminal running.

## 8. Open Application

Open Chrome and visit:

http://localhost:4200

Available features:

- Login and Registration
- User Dashboard
- Document Upload
- AI Assistant
- Chat History
- Admin Panel

## 9. Admin Account Setup

This step is required only when creating a new local admin account.

Register an account using the application first.

Open Git Bash and run:

```bash
docker exec -it spring-rag-pgvector-1 psql -U myuser -d mydatabase -c "UPDATE users SET role = 'ADMIN' WHERE email = 'admin@knowledgeai.com' AND role = 'USER';"
```

Verify registered users:

```bash
docker exec -it spring-rag-pgvector-1 psql -U myuser -d mydatabase -c "SELECT id, email, role, enabled FROM users;"
```

Log out and log in again using the admin account.

This command is intended only for the local development database.

## 10. Verify AI Functionality

1. Log in using a normal user account.
2. Upload a sample PDF or TXT document.
3. Open AI Assistant.
4. Ask a question related to the uploaded document.
5. Verify the AI response.
6. Verify chat history.

Example using the sample HR policy:

Question:

How many annual paid leaves are employees entitled to?

Expected answer:

18 days of annual paid leave.

## 11. Stop Application

Stop Angular using:

```text
Ctrl + C
```

Stop Spring Boot using:

```text
Ctrl + C
```

To stop the database container, open Git Bash:

```bash
cd ~/Downloads/angular-spring-rag-main/angular-spring-rag-main/spring-rag
docker compose stop
```

Close Docker Desktop if no longer required.

Do not delete database volumes unless intentionally resetting data.

## 12. Daily Restart Checklist

- [ ] Open Docker Desktop
- [ ] Start PostgreSQL container
- [ ] Open backend PowerShell
- [ ] Configure Gemini API Key
- [ ] Generate JWT Secret
- [ ] Start Spring Boot Backend
- [ ] Open frontend Git Bash
- [ ] Start Angular Frontend
- [ ] Open localhost:4200
- [ ] Log in and verify application

## 13. Troubleshooting

### Docker is not running

Start Docker Desktop and wait for the engine.

```bash
docker ps
```

### Backend fails to start

Check Java, Docker, database connectivity,
Gemini API Key and JWT Secret configuration.

### Frontend fails to start

Check Node.js and npm:

```bash
node -v
npm -v
```

Install missing dependencies:

```bash
npm install
```

### AI response error

Check:

- Gemini API Key validity
- Gemini model availability
- API quota
- Internet connection
- Backend terminal logs
- Uploaded document availability

### Login fails after restart

Log out and log in again because the JWT secret may have changed.

## 14. Important Security Instructions

- Never upload actual API keys to GitHub.
- Never upload JWT secrets.
- Never publish passwords.
- Never upload private documents.
- Exclude node_modules and target directories.
- Review screenshots before publishing.
- Verify the original project's license before redistribution.

## Developer

Pooja Avhad

Knowledge AI – Multi-Tenant RAG Platform
