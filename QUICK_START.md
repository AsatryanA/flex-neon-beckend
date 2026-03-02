# Quick Start Guide - FlexNeon Backend

## 🚀 Running the Application Locally

### Option 1: Run with Defaults (Development Only)

The application now has default values for all secrets to make local development easier:

```bash
# Just start the application
./mvnw spring-boot:run
```

**Default Configuration:**
- Database: `localhost:5432/flexneon` (user: postgres, password: postgres)
- JWT Secret: Default development key (NOT SECURE - for dev only)
- MinIO: `localhost:9100` (access: minioadmin, secret: minioadmin)
- Google OAuth: Default client ID (won't work unless you use the real one)
- Admin: Email: `admin@flexneon.com`, Password: `Admin123!@#`

### Option 2: Run with Environment Variables (Recommended)

For better security even in development:

```bash
# Set environment variables
export DATABASE_PASSWORD=your_password
export JWT_SECRET=$(openssl rand -base64 32)
export GOOGLE_CLIENT_ID=your_google_client_id
export MINIO_ACCESS_KEY=your_minio_key
export MINIO_SECRET_KEY=your_minio_secret

# Start the application
./mvnw spring-boot:run
```

---

## 📋 Prerequisites

### 1. PostgreSQL Database
```bash
# Install PostgreSQL (macOS)
brew install postgresql@14

# Start PostgreSQL
brew services start postgresql@14

# Create database
psql postgres
CREATE DATABASE flexneon;
\q
```

### 2. MinIO (Object Storage)
```bash
# Install MinIO (macOS)
brew install minio

# Start MinIO
minio server /usr/local/var/minio --address :9100 --console-address :9101

# Access MinIO Console: http://localhost:9101
# Default credentials: minioadmin / minioadmin
```

### 3. Java 17+
```bash
# Check Java version
java -version

# Install Java (if needed)
brew install openjdk@17
```

---

## 🔧 Application Profiles

### Development Profile (default)
```bash
# Runs with default values, includes DataSeeder
./mvnw spring-boot:run
```

### Local Profile
```bash
# Similar to dev, includes DataSeeder
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

### Production Profile
```bash
# Requires ALL environment variables (no defaults)
# DataSeeder will NOT run
export SPRING_PROFILES_ACTIVE=prod
export DATABASE_PASSWORD=<secure_password>
export JWT_SECRET=<secure_jwt_secret>
export GOOGLE_CLIENT_ID=<your_google_client_id>
export MINIO_ACCESS_KEY=<secure_minio_key>
export MINIO_SECRET_KEY=<secure_minio_secret>

./mvnw spring-boot:run
```

---

## 🧪 Testing the API

### 1. Check Health
```bash
curl http://localhost:8080/api/content/features
```

### 2. Register a New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "TestPass123!@#"
  }'
```

### 3. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@flexneon.com",
    "password": "Admin123!@#"
  }'
```

### 4. Access Admin Endpoints
```bash
# Get JWT token from login response
TOKEN="your_jwt_token_here"

curl http://localhost:8080/api/admin/portfolio \
  -H "Authorization: Bearer $TOKEN"
```

---

## ⚠️ Important Security Notes

### Development vs Production

**Development (current setup):**
- ✅ Default values allow quick startup
- ⚠️ **NOT SECURE** - secrets are visible in code
- ✅ DataSeeder creates sample data
- ✅ Debug logging enabled

**Production (required before deployment):**
- ❌ Must remove default values from application.yml
- ✅ All secrets via environment variables
- ✅ DataSeeder disabled
- ✅ INFO-level logging only

### Before Production Deployment:

1. **Set profile to `prod`:**
   ```bash
   export SPRING_PROFILES_ACTIVE=prod
   ```

2. **Generate secure JWT secret:**
   ```bash
   export JWT_SECRET=$(openssl rand -base64 32)
   ```

3. **Set strong database password:**
   ```bash
   export DATABASE_PASSWORD="your_very_secure_password"
   ```

4. **Configure MinIO with secure credentials:**
   ```bash
   export MINIO_ACCESS_KEY="secure_access_key"
   export MINIO_SECRET_KEY="secure_secret_key_at_least_32_chars"
   ```

5. **Change default admin password immediately after first login**

6. **Enable HTTPS** (configure reverse proxy/load balancer)

---

## 🐛 Troubleshooting

### Error: "Could not resolve placeholder 'JWT_SECRET'"
**Solution:** The default value is missing. Update application.yml or set environment variable:
```bash
export JWT_SECRET=YourSuperSecretKeyForJWTTokenGenerationMustBeAtLeast256BitsLong!!
```

### Error: "Connection refused" to PostgreSQL
**Solution:** Ensure PostgreSQL is running:
```bash
brew services start postgresql@14
# or
pg_ctl -D /usr/local/var/postgres start
```

### Error: MinIO connection failed
**Solution:** Start MinIO server:
```bash
minio server /usr/local/var/minio --address :9100
```

### Error: Port 8080 already in use
**Solution:** Change port in application.yml or kill the process:
```bash
lsof -ti:8080 | xargs kill -9
```

---

## 📚 API Documentation

Once the application is running, access:

- **Base URL:** http://localhost:8080
- **Public Endpoints:** `/api/content/*` (no auth required)
- **Auth Endpoints:** `/api/auth/*` (register, login, google)
- **Admin Endpoints:** `/api/admin/*` (requires ADMIN role)

### Key Endpoints:

**Public:**
- `GET /api/content/features` - Get all active features
- `GET /api/content/portfolio` - Get all portfolio items
- `GET /api/content/images/{path}` - Get uploaded images

**Auth:**
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login with email/password
- `POST /api/auth/google` - Google OAuth login
- `GET /api/auth/me` - Get current user info

**Admin (requires JWT token with ADMIN role):**
- `GET /api/admin/portfolio` - Get all portfolio items (including inactive)
- `POST /api/admin/portfolio` - Create portfolio item
- `PUT /api/admin/portfolio/{id}` - Update portfolio item
- `DELETE /api/admin/portfolio/{id}` - Delete portfolio item
- `POST /api/admin/images/upload` - Upload image to MinIO
- `POST /api/admin/users/assign-role` - Assign admin role to user

---

## 🔐 Default Admin Account

**Email:** admin@flexneon.com
**Password:** Admin123!@#

⚠️ **IMPORTANT:** Change this password immediately after first login!

---

## ✅ Next Steps

1. ✅ Application is running locally with defaults
2. ⚠️ Test all endpoints with Postman or curl
3. ⚠️ Review security fixes in `SECURITY_FIXES_COMPLETED.md`
4. ❌ **TODO:** Add comprehensive test suite (0% coverage currently)
5. ❌ **TODO:** Complete remaining tasks (pagination, @Transactional)
6. ❌ **TODO:** Before production: externalize ALL secrets

---

## 📞 Need Help?

- **Security Fixes:** See `SECURITY_FIXES_COMPLETED.md`
- **Environment Variables:** See `.env.example`
- **Issues:** Check logs at `logs/flexneon-backend.log`

---

**Status:** ✅ Ready for local development
**Production Ready:** ❌ NO - Tests and final security hardening required
