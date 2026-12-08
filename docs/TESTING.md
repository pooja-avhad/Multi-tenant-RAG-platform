
# Knowledge AI – Testing Documentation

## 1. Testing Overview

This document describes the functional, integration,
authentication, authorization and AI response testing
performed on the Knowledge AI platform.

The application was tested in a local development environment.

## 2. Testing Environment

| Component | Technology |
|-----------|------------|
| Operating System | Windows |
| Browser | Google Chrome |
| Frontend | Angular 21 |
| Backend | Spring Boot 3.5.9 |
| Database | PostgreSQL 16 |
| Vector Store | PGVector |
| AI Model | Google Gemini |
| Containerization | Docker Desktop |
| API Testing | PowerShell |
| Testing Method | Manual Testing |

## 3. Testing Objectives

- Verify user registration and authentication.
- Validate document upload functionality.
- Verify AI-generated document-based responses.
- Validate user-level data isolation.
- Verify persistent chat history.
- Validate administrative functionality.
- Verify role-based access restrictions.

## 4. Authentication Testing

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| AUTH-01 | Register a new user | Account created | Pass |
| AUTH-02 | Login with valid credentials | Dashboard displayed | Pass |
| AUTH-03 | Login with invalid password | Error message displayed | Pass |
| AUTH-04 | Logout | Redirect to login page | Pass |
| AUTH-05 | Normal user opens admin page | Access restricted | Pass |
| AUTH-06 | Login with disabled account | Access denied | Pass |
| AUTH-07 | Expired JWT token | Authentication rejected | Pending |

## 5. Document Upload Testing

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| DOC-01 | Upload TXT document | Upload successful | Pass |
| DOC-02 | Upload PDF document | Upload successful | Reported Pass |
| DOC-03 | Upload unsupported file | Validation error | Pending |
| DOC-04 | Upload file larger than 10 MB | Upload rejected | Pending |
| DOC-05 | Upload empty file | Validation error | Pending |

### Document Upload Evidence

![Document Upload](../screenshots/05-document-upload.png)

## 6. AI Response Testing

### Test Scenario

Verify whether the AI assistant generates an answer
based on an uploaded HR policy document.

### Sample Document

HR_Policy.txt

Sample document information:

- Annual paid leave: 18 days
- Sick leave: 10 days
- Working hours: 9 AM to 6 PM
- Probation period: 6 months
- Notice period: 60 days

The HR policy is fictional and used for demonstration.

### Test Case

| Field | Details |
|-------|---------|
| Test ID | AI-01 |
| Input | How many annual paid leaves are employees entitled to? |
| Expected Result | 18 days of annual paid leave |
| Actual Result | 18 days of annual paid leave |
| Status | Pass |

### Additional AI Test Cases

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| AI-02 | Ask document-related question | Context-based response | Pass |
| AI-03 | User without uploaded documents | No relevant information message | Pass |
| AI-04 | Gemini API unavailable | Appropriate error handling | Pending |
| AI-05 | Prompt injection attempt | Unsafe document instructions ignored | Pending |

### AI Response Evidence

![AI Assistant](../screenshots/06-ai-assistant.png)

## 7. User-Level Isolation Testing

The application uses authenticated user identifiers
to isolate document retrieval and chat history.

### Test Scenario

1. Login using User A.
2. Upload a sample HR policy document.
3. Ask a question related to the document.
4. Logout from User A.
5. Login using User B.
6. Ask the same question without uploading the document.
7. Verify that User A's document information is not retrieved.

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| ISO-01 | User retrieves own document | Relevant response | Reported Pass |
| ISO-02 | User B queries User A document | No document information retrieved | Pass |
| ISO-03 | User views personal chat history | Only own history displayed | Pass |
| ISO-04 | Direct access to another user's conversation API | Access denied | Pending |
| ISO-05 | Delete another user's conversation through API | Operation rejected | Pending |

## 8. Chat History Testing

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| CHAT-01 | Create new conversation | New conversation created | Pass |
| CHAT-02 | Ask a question | Response displayed | Pass |
| CHAT-03 | Refresh application | Chat history retained | Pass |
| CHAT-04 | Open previous conversation | Previous messages displayed | Pass |
| CHAT-05 | Delete conversation | Conversation removed | Pass |
| CHAT-06 | Login as another user | Separate chat history | Pass |

## 9. Admin Panel Testing

| Test ID | Test Scenario | Expected Result | Status |
|---------|---------------|-----------------|--------|
| ADM-01 | Login as administrator | Admin panel available | Pass |
| ADM-02 | View dashboard statistics | Database statistics displayed | Pass |
| ADM-03 | View registered users | User list displayed | Pass |
| ADM-04 | Search user | Matching users displayed | Pass |
| ADM-05 | Disable normal user | Account disabled | Pass |
| ADM-06 | Enable normal user | Account enabled | Pass |
| ADM-07 | Normal user accesses admin API | HTTP 403 Forbidden | Pass |
| ADM-08 | Admin attempts to disable own account | Operation rejected | Pending |
| ADM-09 | Disabled user reuses existing token | Access denied | Pending |

### Admin Dashboard Evidence

![Admin Dashboard](../screenshots/07-admin-dashboard.png)

## 10. API Authorization Testing

### Test Case: Unauthorized Admin API Access

Test ID: SEC-01

Endpoint:

GET /api/admin/dashboard

Test Procedure:

1. Authenticate using a normal user account.
2. Obtain the user's JWT token.
3. Send an authenticated request to the admin endpoint.
4. Verify the HTTP response status.

Expected Result:

HTTP 403 Forbidden

Actual Result:

HTTP 403 Forbidden

Status: PASS

This confirms that the tested administrative endpoint
enforces backend role-based authorization.

## 11. Bug Report and Resolution

### Bug ID: BUG-001

Title: Login loading indicator remains active after invalid login.

Module: Authentication

Severity: Medium

Priority: High

Steps to Reproduce:

1. Open the login page.
2. Enter invalid login credentials.
3. Click the Sign In button.
4. Observe the loading indicator.

Expected Result:

An error message should be displayed and the login
button should become available again.

Actual Result Before Fix:

The loading indicator remained active.

Resolution:

- Added RxJS finalize handling.
- Added request timeout handling.
- Updated Angular change detection.
- Improved error messages.
- Reset the loading state after request completion.

Retesting Result:

The error message is displayed and the loading
indicator stops.

Status: Fixed and Retested

## 12. Integration Testing

| Integration | Expected Result | Status |
|-------------|-----------------|--------|
| Angular and Spring Boot | REST API communication | Pass |
| Spring Boot and PostgreSQL | Database connectivity | Pass |
| Spring AI and PGVector | Vector storage and retrieval | Pass |
| Spring AI and Google Gemini | AI response generation | Pass |
| JWT and Spring Security | Authenticated API access | Pass |
| Admin Panel and Database | User statistics and management | Pass |

## 13. Application Startup Evidence

### Backend

![Backend Running](../screenshots/01-backend-running.png)

### Frontend

![Frontend Running](../screenshots/02-frontend-running.png)

### Login Page

![Login](../screenshots/03-login.png)

### User Dashboard

![Dashboard](../screenshots/04-dashboard.png)

## 14. Test Status Definitions

- Pass: Functionality verified during local manual testing.
- Reported Pass: Functionality reported as working,
  without independently reviewed test evidence.
- Pending: Test execution or verification is incomplete.

## 15. Future Testing Scope

- JUnit unit testing
- Mockito service testing
- Automated REST API testing
- Selenium WebDriver testing
- Cross-browser testing
- Performance and load testing
- Comprehensive security testing
- Automated regression testing
- CI/CD integration

## 16. Testing Conclusion

The main application workflows were validated through
local manual and integration testing.

Authentication, document upload, AI question answering,
chat history and administrative functionality were
demonstrated successfully.

Additional negative testing, automated testing and
production security validation remain future work.

## Developer and Tester

Pooja Avhad

Knowledge AI – Multi-Tenant RAG Platform
