# Flex Neon Backend - Project Documentation

## Project Overview
**Flex Neon Backend** is a Spring Boot 3.2.5 REST API for a portfolio/rental service platform with user authentication, content management, and admin functionality.

- **Package**: `com.flexneon.backend`
- **Java Version**: 17
- **Build Tool**: Maven
- **Database**: PostgreSQL
- **Object Storage**: MinIO

## Tech Stack

### Core Framework
- **Spring Boot 3.2.5** - Main framework
- **Spring Web** - REST API
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database ORM with Hibernate
- **Spring Validation** - Bean validation

### Security & Authentication
- **JWT (JJWT 0.12.5)** - Token-based authentication
- **Google OAuth 2.0** - Social login via Google API Client 2.2.0
- Custom JWT implementation with bearer tokens

### Database & Storage
- **PostgreSQL** - Primary relational database
- **Hibernate** - ORM with auto DDL update
- **MinIO 8.5.12** - S3-compatible object storage for images/files

### Developer Tools
- **Lombok** - Reduce boilerplate code
- **SLF4J/Logback** - Logging framework

## Project Structure

```
src/main/java/com/flexneon/backend/
├── FlexNeonBackendApplication.java    # Main Spring Boot application
├── config/                             # Spring configuration classes
├── controller/                         # REST controllers
│   ├── AuthController.java            # /api/auth endpoints
│   ├── ContentController.java         # /api/content endpoints
│   └── admin/                         # /api/admin endpoints
├── dto/                               # Data Transfer Objects
│   ├── RegisterRequest.java
│   ├── LoginRequest.java
│   ├── AuthResponse.java
│   ├── UserInfoResponse.java
│   ├── UpdateLanguageRequest.java
│   ├── admin/                         # Admin-related DTOs
│   └── content/                       # Content management DTOs
├── entity/                            # JPA entities
│   ├── User.java                      # Core user entity with auth
│   └── [content entities...]
├── exception/                         # Custom exceptions and handlers
├── repository/                        # Spring Data JPA repositories
├── security/                          # Security configuration
│   └── CustomUserDetails.java        # User details implementation
└── service/                          # Business logic services
    ├── AuthService.java              # Authentication logic
    ├── AdminUserService.java         # Admin user management
    ├── ContentService.java           # Content CRUD operations
    ├── GoogleTokenVerifier.java      # Google OAuth verification
    ├── MinioService.java             # File/image upload to MinIO
    └── PortfolioService.java         # Portfolio management
```

## Key Files & Locations

### Configuration
- **pom.xml** - Maven dependencies and build configuration
- **src/main/resources/application.yml** - Application configuration with environment variables
- **src/main/resources/logback-spring.xml** (if exists) - Logging configuration

### Database Scripts
- **create-admin.sql** - SQL script to create admin users
- **sql/add_user_language.sql** - Migration to add language column
- **sql/db_schema_audit_and_prune.sql** - Database cleanup/audit script

### Entity Details
- **User.java** (line 17-53) - Core user entity
  - Fields: id, email, password, name, provider, providerId, role, language
  - AuthProvider enum: LOCAL, GOOGLE
  - Default role: "USER"
  - Default language: "en" (max 5 chars)
  - Timestamps: createdAt, updatedAt

## Code Conventions & Patterns

### General Patterns
1. **Lombok annotations** - Use `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`, `@Builder` for entities/DTOs
2. **Constructor injection** - Use `@RequiredArgsConstructor` with final fields for dependency injection
3. **Logging** - Use `@Slf4j` and log important operations (register, login, updates)
4. **Validation** - Use Jakarta validation annotations (`@Valid`, `@NotNull`, `@Email`, etc.)
5. **Response entities** - Controllers return `ResponseEntity<T>` for consistent responses

### REST API Structure
- **Base paths**:
  - `/api/auth` - Authentication endpoints
  - `/api/content` - Content management (protected)
  - `/api/admin` - Admin operations (ADMIN role required)

### Authentication Flow
1. User registers via `/api/auth/register` (local) or `/api/auth/google` (OAuth)
2. Backend returns JWT token in AuthResponse
3. Client sends JWT in `Authorization: Bearer <token>` header
4. Spring Security validates token and injects `@AuthenticationPrincipal CustomUserDetails`

### File Upload Pattern
- MinIO service handles file uploads to S3-compatible storage
- Images stored in `flexportfolio` bucket (configurable)
- Returns public URLs for uploaded files

## Database Configuration

### Connection
- **URL**: `jdbc:postgresql://localhost:5432/flexneon` (default)
- **Driver**: org.postgresql.Driver
- **Hibernate DDL**: `update` (auto-creates/updates schema)

### Environment Variables
Set these in production:
- `DATABASE_URL` - PostgreSQL connection URL
- `DATABASE_USERNAME` - Database user
- `DATABASE_PASSWORD` - Database password

## Environment Variables Reference

| Variable | Purpose | Default (Dev Only) |
|----------|---------|-------------------|
| `DATABASE_URL` | PostgreSQL connection | `jdbc:postgresql://localhost:5432/flexneon` |
| `DATABASE_USERNAME` | DB username | `postgres` |
| `DATABASE_PASSWORD` | DB password | `postgres` |
| `JWT_SECRET` | JWT signing key (≥256 bits) | Dev key (change in prod!) |
| `JWT_EXPIRATION_MS` | Token expiration | `86400000` (24h) |
| `GOOGLE_CLIENT_ID` | Google OAuth client ID | Dev client ID |
| `MINIO_ENDPOINT` | MinIO server URL | `http://localhost:9100` |
| `MINIO_ACCESS_KEY` | MinIO access key | `minioadmin` |
| `MINIO_SECRET_KEY` | MinIO secret key | `minioadmin` |
| `MINIO_BUCKET` | S3 bucket name | `flexportfolio` |
| `APP_PUBLIC_BASE_URL` | Public API base URL | `http://localhost:8080` |

⚠️ **Security Warning**: Generate production JWT secret with `openssl rand -base64 32`

## Common Tasks

### Build & Run
```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Package JAR
mvn package
```

### Database Operations
```bash
# Apply SQL scripts
psql -U postgres -d flexneon -f create-admin.sql
psql -U postgres -d flexneon -f sql/add_user_language.sql
```

### Common Development Commands
```bash
# Check current branch and status
git status

# View recent logs
tail -f logs/flexneon-backend.log

# Test endpoints (example)
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password"}'
```

## Recent Changes & Focus Areas

### Current Working State (as of last session)
Modified files:
- `create-admin.sql` - Admin user creation script updates
- `AuthController.java` - Added language update endpoint
- `UserInfoResponse.java` - Added language field to response
- `User.java` - Added language field (varchar(5), default 'en')
- `AuthService.java` - Added updateLanguage() method

New files:
- `sql/add_user_language.sql` - Migration for language column
- `UpdateLanguageRequest.java` - DTO for language update

### Admin Panel Development
Recent commits focus on admin panel functionality:
- Admin user management via `/api/admin` endpoints
- Role assignment and password management
- Admin authentication and authorization

### Key Features Implemented
1. **User Authentication**
   - Email/password registration and login
   - Google OAuth integration
   - JWT token generation and validation

2. **User Management**
   - Current user info endpoint (`GET /api/auth/me`)
   - Language preference support (en, hy, ru, etc.)
   - Admin role management

3. **Content Management**
   - Portfolio items, rental packages, occasions
   - FAQ, team members, site settings
   - Image uploads via MinIO

4. **Admin Operations**
   - User list and management
   - Role assignment (USER/ADMIN)
   - Password changes

## Security Considerations

1. **Password Storage** - Use BCrypt (handled by Spring Security)
2. **JWT Tokens** - Validate on every request, check expiration
3. **Role-Based Access** - Protect admin endpoints with `@PreAuthorize("hasRole('ADMIN')")`
4. **Input Validation** - Always use `@Valid` on request bodies
5. **SQL Injection** - Use JPA/Hibernate parameterized queries (automatic)
6. **File Upload** - Validate file types and sizes (max 10MB configured)

## Testing Strategy

### Unit Tests
- Service layer: Mock repositories with Mockito
- Controller layer: Use `@WebMvcTest` with MockMvc

### Integration Tests
- Use `@SpringBootTest` for full context
- Test database: Use Testcontainers for PostgreSQL
- Mock external services: Google OAuth, MinIO

## Troubleshooting

### Common Issues

**JWT Token Invalid**
- Check JWT_SECRET matches in all environments
- Verify token hasn't expired (default 24h)
- Ensure Bearer prefix in Authorization header

**Database Connection Failed**
- Verify PostgreSQL is running: `pg_isready`
- Check connection URL, username, password
- Ensure database 'flexneon' exists

**MinIO Upload Fails**
- Check MinIO server is running on port 9100
- Verify bucket 'flexportfolio' exists
- Check access key and secret key

**Google OAuth Fails**
- Verify GOOGLE_CLIENT_ID is correct
- Check token from frontend is valid
- Ensure Google API client library version matches

## Code Review Checklist

When making changes, verify:
- [ ] Lombok annotations used correctly (`@Data` vs `@Getter/@Setter`)
- [ ] Dependency injection via constructor (final fields + `@RequiredArgsConstructor`)
- [ ] Input validation on DTOs (`@Valid`, `@NotNull`, `@Email`, etc.)
- [ ] Logging added for important operations (`log.info`, `log.error`)
- [ ] Exceptions handled gracefully (use custom exceptions)
- [ ] Security annotations on protected endpoints
- [ ] Database migrations documented (add SQL scripts to sql/)
- [ ] Tests written for new functionality

## Future Enhancements (Ideas)

- [ ] Refresh token mechanism (current: single JWT token)
- [ ] Email verification on registration
- [ ] Password reset flow
- [ ] Rate limiting on auth endpoints
- [ ] Audit logging for admin operations
- [ ] Multi-language content support (i18n)
- [ ] File upload progress tracking
- [ ] Webhook notifications

## Documentation & Resources

### Spring Boot Documentation
- Spring Security: https://spring.io/projects/spring-security
- Spring Data JPA: https://spring.io/projects/spring-data-jpa
- Spring Web: https://spring.io/guides/gs/rest-service/

### Libraries
- JJWT: https://github.com/jwtk/jjwt
- MinIO Java SDK: https://docs.min.io/docs/java-client-api-reference.html
- Google API Client: https://developers.google.com/api-client-library/java

---

**Last Updated**: 2026-03-06
**Maintained By**: Development Team
**Version**: 0.0.1-SNAPSHOT
