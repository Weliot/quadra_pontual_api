# Quadra Pontual - Backend System

## 📋 Business Overview

**Quadra Pontual** is a comprehensive sports facility management and reservation system designed to streamline the booking and administration of sports establishments. This backend application enables businesses to manage their sports facilities (courts, fields, etc.) and provide customers with a seamless reservation platform.

### Business Value

- **Facility Management**: Manage multiple sports establishments and their associated courts/quadras
- **Reservation System**: Allow customers to book sports facilities with time-based reservations
- **User Management**: Secure authentication and user profile management
- **Data Security**: Encrypted password storage and JWT-based authentication

## 🎯 Key Features

| Feature | Description |
|---------|-------------|
| **User Management** | Register, authenticate, and manage user profiles |
| **Establishment Management** | Create and manage sports establishments |
| **Court/Quadra Management** | Add and configure sports courts within establishments |
| **Reservation System** | Book courts with specific date/time slots |
| **API Documentation** | Interactive Swagger/OpenAPI documentation |
| **Security** | JWT authentication and bcrypt password encryption |

## 🏗️ Project Architecture

### Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 21 | Programming Language |
| **Spring Boot** | 3.5.11 | Framework |
| **Spring Security** | - | Authentication & Authorization |
| **Spring Data JPA** | - | Database Access |
| **Hibernate** | - | ORM |
| **Oracle Database** | 11g+ | Primary Database |
| **Maven** | - | Build Tool |
| **Swagger/OpenAPI** | 2.8.15 | API Documentation |
| **Lombok** | - | Code Generation |

### Application Structure

```
quadra-pontual-backend/
├── src/
│   ├── main/
│   │   ├── java/br/com/quadrapontual/quadra_pontual_backend/
│   │   │   ├── config/              # Configuration classes
│   │   │   │   ├── ConfigUsers.java
│   │   │   │   ├── OracleConfig.java
│   │   │   │   ├── PassConfig.java
│   │   │   │   └── SwaggerConfig.java
│   │   │   ├── controller/          # REST API endpoints
│   │   │   │   ├── UsuarioController.java
│   │   │   │   ├── EstabelecimentoController.java
│   │   │   │   ├── QuadraController.java
│   │   │   │   └── ReservaController.java
│   │   │   ├── domain/model/        # Entity models
│   │   │   │   ├── Usuario.java
│   │   │   │   ├── Estabelecimento.java
│   │   │   │   ├── Quadra.java
│   │   │   │   └── Reserva.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── CreateUsuarioDTO.java
│   │   │   │   ├── CreateEstabelecimentoDTO.java
│   │   │   │   ├── CreateQuadraDTO.java
│   │   │   │   ├── CreateReservaDTO.java
│   │   │   │   └── response/
│   │   │   ├── service/             # Business logic
│   │   │   │   ├── UsuarioService.java
│   │   │   │   ├── EstabelecimentoService.java
│   │   │   │   ├── QuadraService.java
│   │   │   │   └── ReservaService.java
│   │   │   └── infrastructure/      # Infrastructure layer
│   │   │       └── persistence/     # Repository interfaces
│   │   └── resources/
│   │       └── application.properties
│   └── test/                        # Unit tests
├── pom.xml
└── README.md
```

## 📦 Prerequisites

Before running the application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Java 21 or higher
- **Maven**: 3.6.0 or higher
- **Oracle Database**: 11g or higher (Cloud or Local)
- **Git**: For version control

### Installation Verification

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

## 🗄️ Oracle Database Configuration

### Step 1: Oracle Database Connection Details Required

You will need the following information from your Oracle Database:

| Parameter | Example | Description |
|-----------|---------|-------------|
| **Host** | `adb.sa-saopaulo-1.oraclecloud.com` | Database server address |
| **Port** | `1522` | Connection port (default: 1521) |
| **Service Name** | `quadrapontualdb_high.adb.oraclecloud.com` | Oracle service name |
| **Username** | `observador` | Database user |
| **Password** | `YourPassword123` | Database password |
| **Connection Type** | `tcps` | Secure or thin connection |

### Step 2: Download Oracle JDBC Driver

The OJDBC 11 driver is already configured in `pom.xml`. Maven will download it automatically when building the project.

### Step 3: Database Connection String Examples

#### For Oracle Cloud Autonomous Database (tcps/Secure):
```
jdbc:oracle:thin:@(description=(retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=adb.sa-saopaulo-1.oraclecloud.com))(connect_data=(service_name=quadrapontualdb_high.adb.oraclecloud.com))(security=(ssl_server_dn_match=yes)))
```

#### For Local Oracle Database (Basic thin):
```
jdbc:oracle:thin:@localhost:1521:ORCL
```

#### For Oracle Express Edition:
```
jdbc:oracle:thin:@localhost:1521:XE
```

## ⚙️ Application Configuration

### Configuration File: `application.properties`

The main configuration file is located at:
```
src/main/resources/application.properties
```

### Configuration Parameters

#### 1. **Application Name**
```properties
# Application identifier
spring.application.name=QuadraPontualBackEnd
```

#### 2. **Oracle Database Connection**
```properties
# Database URL - REQUIRED
# Update with your actual Oracle database connection string
spring.datasource.url=jdbc:oracle:thin:@(description=(retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=YOUR_HOST))(connect_data=(service_name=YOUR_SERVICE_NAME))(security=(ssl_server_dn_match=yes)))

# Database Username - REQUIRED
# Replace 'observador' with your database user
spring.datasource.username=your_database_user

# Database Password - REQUIRED
# Replace with your actual database password
spring.datasource.password=your_database_password

# JDBC Driver Class
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver
```

#### 3. **Hibernate / JPA Configuration**
```properties
# Hibernate Dialect for Oracle Database
spring.jpa.database-platform=org.hibernate.dialect.OracleDialect

# Show SQL queries in console (set to false in production)
spring.jpa.show-sql=true

# Format SQL queries for better readability
spring.jpa.properties.hibernate.format_sql=true
```

#### 4. **Database Schema Management**
```properties
# DDL Auto Strategy
# Options:
#   - create          : Drop and recreate tables on startup
#   - create-drop     : Drop and recreate tables at startup/shutdown
#   - update          : Update existing tables (recommended for production)
#   - validate        : Only validate the schema
#   - none            : Do nothing
spring.jpa.hibernate.ddl-auto=create
```

#### 5. **Security Configuration**
```properties
# BCrypt Password Encoder Secret Key
# Used for password encryption - CHANGE THIS IN PRODUCTION!
spring:
    datasource:
        password:
            encoder:
                secret=ChaveTesteChaveTesteSpringBoot1234567890
```

## 📝 Configuration Examples

### Example 1: Development Environment (Local Oracle)

```properties
spring.application.name=QuadraPontualBackEnd

# Oracle Local Connection
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:ORCL
spring.datasource.username=scott
spring.datasource.password=tiger
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.OracleDialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# DDL Strategy - Create tables automatically
spring.jpa.hibernate.ddl-auto=create

# Security
spring:
    datasource:
        password:
            encoder:
                secret=DevelopmentSecretKeyOnly123456
```

### Example 2: Production Environment (Oracle Cloud)

```properties
spring.application.name=QuadraPontualBackEnd

# Oracle Cloud Autonomous Database
spring.datasource.url=jdbc:oracle:thin:@(description=(retry_count=20)(retry_delay=3)(address=(protocol=tcps)(port=1522)(host=adb.sa-saopaulo-1.oraclecloud.com))(connect_data=(service_name=quadrapontualdb_high.adb.oraclecloud.com))(security=(ssl_server_dn_match=yes)))
spring.datasource.username=admin
spring.datasource.password=ProdSecurePassword123!@#
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.OracleDialect
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false

# DDL Strategy - Update only (safer for production)
spring.jpa.hibernate.ddl-auto=update

# Security
spring:
    datasource:
        password:
            encoder:
                secret=ProductionSecureKeyChangeThis!@#$%^&*123
```

### Example 3: Testing Environment (In-Memory H2)

```properties
spring.application.name=QuadraPontualBackEnd

# H2 In-Memory Database for testing
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# DDL Strategy
spring.jpa.hibernate.ddl-auto=create-drop

# Security
spring:
    datasource:
        password:
            encoder:
                secret=TestingSecretKeyOnly123456
```

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/yourusername/quadra-pontual-backend.git
cd quadra-pontual-backend
```

### Step 2: Configure Application Properties

Edit the `application.properties` file with your database credentials:

```bash
# Edit the file
# Windows
notepad src/main/resources/application.properties

# macOS/Linux
nano src/main/resources/application.properties
```

### Step 3: Build the Project

```bash
# Using Maven wrapper (Windows)
mvnw clean install

# Using Maven wrapper (macOS/Linux)
./mvnw clean install

# Or using Maven directly
mvn clean install
```

### Step 4: Run the Application

```bash
# Using Maven
mvn spring-boot:run

# Or execute the JAR file
java -jar target/quadra-pontual-backend-0.0.1-SNAPSHOT.jar
```

### Step 5: Verify the Application

Access the API documentation:
```
http://localhost:8080/swagger-ui.html
```

## 📚 API Endpoints

### Core Resources

#### **Users (Usuário)**
- `GET /usuarios/usuarioPorcpf/{cpfUsuario}` - Get user by CPF
- `POST /usuarios` - Create new user
- `GET /usuarios` - List all users

#### **Establishments (Estabelecimento)**
- `GET /estabelecimentos` - List all establishments
- `POST /estabelecimentos` - Create new establishment
- `GET /estabelecimentos/{id}` - Get establishment details

#### **Courts/Quadras**
- `GET /quadras` - List all courts
- `POST /quadras` - Create new court
- `GET /quadras/{id}` - Get court details

#### **Reservations (Reserva)**
- `GET /reservas` - List all reservations
- `POST /reservas` - Create new reservation
- `GET /reservas/{id}` - Get reservation details

**Note**: Complete API documentation is available at `/swagger-ui.html` after starting the application.

## 🔐 Security Features

### Authentication
- JWT (JSON Web Token) based authentication
- Token required for all API endpoints
- Token must be passed in `Authorization` header: `Bearer <token>`

### Password Security
- BCrypt encryption with configurable secret key
- Never store plain text passwords
- Always update `spring.datasource.password.encoder.secret` in production

### Best Practices
1. ✅ Change default passwords before deploying
2. ✅ Use HTTPS/TLS in production
3. ✅ Rotate security keys regularly
4. ✅ Store credentials in environment variables, not in code
5. ✅ Enable SSL/TLS for database connections

## 🔧 Environment Variables (Recommended for Production)

Create a `.env` file (not committed to Git):

```bash
# Database Configuration
DB_URL=jdbc:oracle:thin:@adb.sa-saopaulo-1.oraclecloud.com:1522:quadrapontualdb_high
DB_USERNAME=admin
DB_PASSWORD=your_secure_password

# Security
SECURITY_SECRET_KEY=your_super_secure_key_here

# Application
APP_PORT=8080
```

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=QuadraPontualBackEndApplicationTests

# Run with coverage
mvn test jacoco:report
```

## 📦 Build & Deployment

### Create Production JAR

```bash
mvn clean package -DskipTests
```

## 📞 Support & Contact

| Role | Contact |
|------|---------|
| Development Team | mendes.neto102@gmail.com |
| Issues & Bugs | GitHub Issues |
| Documentation | This README & Swagger API Docs |

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📝 Changelog

### Version 0.0.1 (Current)
- Initial release
- User management system
- Establishment management
- Court/Quadra management
- Reservation system
- JWT authentication
- Swagger API documentation

---

**Last Updated**: March 2026  
**Application Version**: 0.0.1-SNAPSHOT  
**Java Version**: 21  
**Spring Boot Version**: 3.5.11
