# 🔗 MiniLink

MiniLink is an AI-powered URL shortener built with **Java, Spring Boot, and PostgreSQL**. Instead of random hashes, it uses the **Google Gemini API** to generate readable, contextual short links (e.g., `/netflix-browse`), with an automatic random-code fallback if the AI service is unavailable.

## 🛠️ Tech Stack
- **Backend:** Java 17+, Spring Boot 3, Spring Web, Spring Data JPA, Jakarta Validation
- **Database:** PostgreSQL (containerized via Docker Compose)
- **External API & Docs:** Google Gemini API (`RestClient` + Jackson `ObjectMapper`), Swagger UI

## ⚙️ How It Works
1. **`POST /api/urls`** — Validates the incoming URL (`@NotBlank`, `@URL`), requests a contextual alias from Gemini, falls back to a random code on failure, and saves the mapping in PostgreSQL.
2. **`GET /{shortCode}`** — Looks up the short code in the database and redirects to the original URL.

## 🚀 Quick Start
1. Start PostgreSQL: `docker-compose up -d`
2. Set `gemini.api.key` in `src/main/resources/application.properties`
3. Run the app: `./mvnw spring-boot:run`
4. Test endpoints at `http://localhost:8080/swagger-ui/index.html`
