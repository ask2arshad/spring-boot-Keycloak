Perfect 👍 — here’s a complete and professional **`README.md`** you can drop into your Spring Boot School ERP project root (`/Users/arshad/Documents/edtech/edversify/README.md`).

It includes:
✅ Project overview
✅ Tech stack
✅ Setup (PostgreSQL + Keycloak)
✅ How to run
✅ API testing (Postman / cURL)
✅ Useful commands

---

```markdown
# 🏫 Edversify — School & College ERP Backend

A **Spring Boot 3.5.7**-based ERP backend for schools and colleges — designed for scalability, data security, and clean modular architecture.

---

## 🚀 Features

- Multi-tenant architecture (`/api/v1/tenants`)
- Secure authentication & authorization via **Keycloak (OAuth2 + JWT)**
- PostgreSQL relational database with **Spring Data JPA**
- RESTful APIs following clean layered structure
- API documentation with **Swagger UI**
- Ready for Docker, Flyway, and cloud deployment

---

## 🧱 Tech Stack

| Component | Technology |
|------------|-------------|
| Backend Framework | Spring Boot 3.5.7 |
| Language | Java 21 |
| Database | PostgreSQL 14+ |
| ORM | Hibernate / JPA |
| Security | Keycloak (OIDC + JWT Resource Server) |
| API Docs | SpringDoc OpenAPI / Swagger |
| Build Tool | Maven Wrapper (`./mvnw`) |
| Dev Tools | IntelliJ IDEA or VS Code |

---

## 📁 Project Structure

```

edversify/
├── src/
│   ├── main/
│   │   ├── java/com/edversify/edversify/
│   │   │   ├── EdversifyApplication.java
│   │   │   ├── tenants/
│   │   │   │   ├── Tenant.java
│   │   │   │   ├── TenantRepository.java
│   │   │   │   └── TenantController.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/
│   └── test/
├── pom.xml
├── README.md
└── .gitignore

````

---

## ⚙️ Prerequisites

1. **Install Java 21**
   ```bash
   java -version
````

2. **Install Maven (optional)** — project already has `mvnw`

3. **Install PostgreSQL 14+**

   ```bash
   psql -U postgres
   CREATE DATABASE edversify;
   ```

4. **Install Keycloak (latest version)**

   ```bash
   cd ~/Downloads
   unzip keycloak-<version>.zip
   cd keycloak-<version>/bin
   ./kc.sh start-dev
   ```

   Open Keycloak: [http://localhost:8080](http://localhost:8080)

5. **Create Realm & Client**

   * Realm: `erp`
   * Client ID: `school-erp`
   * Type: `OpenID Connect`
   * Direct Access Grants: **ON**
   * Valid Redirect URI: `http://localhost:8088/*`
   * Web Origins: `*`

6. **Add a test user**

   * Username: `arshad`
   * Password: `postgres`
   * Temporary password: **OFF**
   * Clear required actions

---

## 🧾 Configuration

Update `src/main/resources/application.yml`:

```yaml
server:
  port: 8088

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/edversify
    username: arshad
    password: postgres
  jpa:
    hibernate:
      ddl-auto: update
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: http://localhost:8080/realms/erp

app:
  security:
    mode: RESOURCE_SERVER
```

---

## ▶️ Run the Project

### Using Maven Wrapper

```bash
./mvnw spring-boot:run
```

### Or build and run JAR

```bash
./mvnw clean package
java -jar target/edversify-0.0.1-SNAPSHOT.jar
```

Once started, visit:

```
http://localhost:8088/actuator/health
```

You should see:
`{"status":"UP"}` ✅

---

## 🧪 API Testing

### 1️⃣ Get Access Token

```bash
TOKEN=$(curl -s -X POST "http://localhost:8080/realms/erp/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "client_id=school-erp" \
  -d "grant_type=password" \
  -d "username=arshad" \
  -d "password=postgres" | jq -r .access_token)
```

### 2️⃣ Create Tenant

```bash
curl -X POST http://localhost:8088/api/v1/tenants \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name":"ABC Public School","code":"ABC","timezone":"Asia/Kolkata"}'
```

### 3️⃣ List Tenants

```bash
curl -X GET http://localhost:8088/api/v1/tenants \
  -H "Authorization: Bearer $TOKEN"
```

### 4️⃣ Swagger UI

```
http://localhost:8088/swagger
```

---

## 🧰 Development Tips

* To enable hot reload:
  Add this dependency in `pom.xml`:

  ```xml
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
  </dependency>
  ```
* Restart automatically in IntelliJ or VS Code.

---

## 🐘 Database Check (pgAdmin / psql)

```sql
SELECT id, name, code, timezone FROM tenants;
```

---

## 🧠 Common Commands

| Action                 | Command                  |
| ---------------------- | ------------------------ |
| Run app                | `./mvnw spring-boot:run` |
| Stop app               | `Ctrl + C`               |
| Build JAR              | `./mvnw clean package`   |
| DB migrations (Flyway) | `./mvnw flyway:migrate`  |
| Format code            | `./mvnw spotless:apply`  |

---

## 🧩 License

This project is licensed under the **MIT License** — free to use, modify, and distribute.

---

## 👨‍💻 Author

**Arshad Khan**
Backend Developer • Java | Spring Boot | Keycloak | PostgreSQL
📧 [ask2arshad@gmail.com](mailto:ask2arshad@gmail.com)

---

````

---

### ✅ Next Steps

1. Create the file in your project root:
   ```bash
   cd /Users/arshad/Documents/edtech/edversify
   touch README.md
````

2. Paste the content above.
3. Track it with Git:

   ```bash
   git add README.md
   git commit -m "docs: add detailed README for setup and usage"
   git push origin main
   ```

---

Would you like me to add a **`.gitignore`** file too (optimized for Spring Boot + IntelliJ + macOS)?
