# Docker Assignment - Spring Boot & FastAPI Integration

This project demonstrates containerization of Python FastAPI and Spring Boot applications with inter-service communication and environment variable management.

## Project Structure

```
DockerAssignment-01/
├── docker-compose.yml          # Docker Compose configuration
├── py_api/                     # Python FastAPI application
│   ├── Dockerfile             # Python app Dockerfile
│   ├── server.py              # FastAPI server code
│   ├── requirements.txt       # Python dependencies
│   └── README.md              # Python app documentation
├── spring-api/                # Spring Boot application
│   ├── Dockerfile             # Java app Dockerfile
│   ├── build.gradle           # Gradle build file
│   ├── src/main/java/com/example/demo/
│   │   └── SpringApiApplication.java  # Main Spring Boot application
│   └── ...                    # Other Spring Boot files
└── README.md                  # This file
```

## Task 1: Python Application Containerization

### Features
- **FastAPI** web framework
- **Environment variable** support for secrets
- **Health check** endpoint
- **Secrets** endpoint that reads from environment

### Environment Variables
- `APP_SECRET`: Secret key passed to the FastAPI container

### Endpoints
- `GET /heath` - Health check endpoint
- `GET /secrets` - Returns the secret from environment variable
- `POST /ping` - Ping-pong endpoint with request details

### Docker Commands
```bash
# Build the Python image
cd py_api
docker build -t py_app .

# Run with environment variable
docker run -p 8000:8080 -e APP_SECRET=my_super_secret_key_2024 py_app

# Push to registry (replace with your registry)
docker tag py_app your-registry/py_app:latest
docker push your-registry/py_app:latest

# Pull and run from registry
docker pull your-registry/py_app:latest
docker run -p 8000:8080 -e APP_SECRET=my_super_secret_key_2024 your-registry/py_app:latest
```

## Task 2: Spring Boot Application Containerization

### Features
- **Spring Boot** web framework
- **REST endpoints** for communication
- **HTTP client** to call FastAPI services
- **HTML responses** to display FastAPI data

### Environment Variables
- `SPRING_PROFILES_ACTIVE`: Spring profile configuration

### Endpoints
- `GET /` - Home page with navigation links
- `GET /hello` - Simple hello world endpoint
- `GET /call-fastapi` - Calls FastAPI health endpoint and displays response
- `GET /fastapi-secrets` - Calls FastAPI secrets endpoint and displays response

### Docker Commands
```bash
# Build the Spring Boot image
cd spring-api
docker build -t java_app .

# Run with environment variable
docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=production java_app
```

## Docker Compose Configuration

The `docker-compose.yml` file orchestrates both services with proper dependencies:

### Service Configuration
- **py_app**: FastAPI container with secret environment variable
- **java_app**: Spring Boot container that depends on py_app

### Key Features
- **Dependency management**: Java app only starts after Python app is running
- **Environment variables**: Passed without using .env files
- **Port mapping**: 
  - FastAPI: `localhost:8000` → `container:8080`
  - Spring Boot: `localhost:8080` → `container:8080`
- **Internal networking**: Services communicate using container names

## Getting Started

### Prerequisites
- Docker and Docker Compose installed
- Java 17+ (for local development)
- Python 3.8+ (for local development)

### Quick Start
1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd DockerAssignment-01
   ```

2. **Build all images**
   ```bash
   # Build Python app
   docker build -t py_app ./py_api
   
   # Build Spring Boot app
   docker build -t java_app ./spring-api
   ```

3. **Run with Docker Compose**
   ```bash
   docker compose up -d
   ```

4. **Access the applications**
   - Spring Boot: http://localhost:8080
   - FastAPI: http://localhost:8000

### Testing the Integration

1. **Test FastAPI directly**
   ```bash
   # Health check
   curl http://localhost:8000/heath
   
   # Secrets endpoint
   curl http://localhost:8000/secrets
   ```

2. **Test Spring Boot calling FastAPI**
   ```bash
   # Health check via Spring Boot
   curl http://localhost:8080/call-fastapi
   
   # Secrets via Spring Boot
   curl http://localhost:8080/fastapi-secrets
   ```

3. **Web Interface**
   - Visit http://localhost:8080 in your browser
   - Click on the links to see FastAPI responses displayed on web pages

## Environment Variables

### Python Application (py_app)
- `APP_SECRET=my_super_secret_key_2024` - Secret key for the application

### Spring Boot Application (java_app)
- `SPRING_PROFILES_ACTIVE=production` - Spring profile configuration

## Registry Operations

### Pushing Images
```bash
# Tag images for your registry
docker tag py_app your-registry-url/py_app:latest
docker tag java_app your-registry-url/java_app:latest

# Push to registry
docker push your-registry-url/py_app:latest
docker push your-registry-url/java_app:latest
```

### Pulling Images
```bash
# Pull from registry
docker pull your-registry-url/py_app:latest
docker pull your-registry-url/java_app:latest

# Run pulled images
docker run -p 8000:8080 -e APP_SECRET=my_super_secret_key_2024 your-registry-url/py_app:latest
docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=production your-registry-url/java_app:latest
```

## Development

### Local Development
1. **Python FastAPI**
   ```bash
   cd py_api
   pip install -r requirements.txt
   APP_SECRET=my_super_secret_key_2024 uvicorn server:app --host 0.0.0.0 --port 8080
   ```

2. **Spring Boot**
   ```bash
   cd spring-api
   ./gradlew bootRun
   ```

### Rebuilding and Restarting
```bash
# Stop containers
docker compose down

# Rebuild images
docker build -t py_app ./py_api
docker build -t java_app ./spring-api

# Restart
docker compose up -d
```

### Checking Logs
```bash
# View logs for all services
docker compose logs

# View logs for specific service
docker compose logs py_app
docker compose logs java_app

# Follow logs in real-time
docker compose logs -f
```

### Health Checks
```bash
# Check if containers are running
docker compose ps

# Test connectivity
curl http://localhost:8000/heath
curl http://localhost:8080/hello
```

## Technologies Used

- **FastAPI**: Modern Python web framework
- **Spring Boot**: Java web framework
- **Docker**: Containerization platform
- **Docker Compose**: Multi-container orchestration
- **Gradle**: Build tool for Spring Boot
- **uvicorn**: ASGI server for FastAPI