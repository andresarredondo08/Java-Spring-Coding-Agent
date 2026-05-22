# Java Spring Coding Agent
- AI-powered coding assistant focused on Java and Spring Boot development.

    - This project demonstrates how to integrate a Large Language Model (LLM) into a Spring Boot application using the Gemini API.
    - The agent can answer technical questions related to:

        - Java
        - Spring Boot
        - JPA/Hibernate
        - REST APIs
        - Microservices
        - Backend architecture
---

# 🚀 Technologies

- Java 21
- Spring Boot 3
- Spring Web
- Spring WebFlux
- Lombok
- Gemini API
- Maven
---

# ⚙️ Configuration
1. Create a Gemini API Key

Go to:

https://aistudio.google.com/app/apikey

Create a new API Key.

Configure application.yml

---

# 📡 API Endpoint
- Ask the AI Agent
- Request
- POST /agent/ask
- Content-Type: application/json
- Body
 ```json
{
  "prompt": "Explain dependency injection in Spring Boot"
}
```