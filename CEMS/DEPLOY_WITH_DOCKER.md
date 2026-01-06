# 🐳 Deploy CEMS Using Dockerfile - Step by Step Guide

## Prerequisites

- ✅ Docker Desktop installed ([Download](https://docs.docker.com/get-docker/))
- ✅ Docker Compose installed (comes with Docker Desktop)
- ✅ 8 GB RAM available
- ✅ 10 GB free disk space

## Quick Deployment (5 Minutes)

### Step 1: Navigate to Project Directory

```bash
cd CEMS
```

### Step 2: Create Environment File

**Windows:**
```cmd
copy env.example .env
```

**Linux/Mac:**
```bash
cp env.example .env
```

### Step 3: Edit Environment Variables (Optional)

Open `.env` file and update at minimum:
- `POSTGRES_PASSWORD` - Change to secure password
- `JWT_SECRET` - Can use default for testing
- `ENCRYPTION_KEY` - Can use default for testing

### Step 4: Build and Start All Services

```bash
docker-compose up -d --build
```

This command will:
1. Build all Docker images from Dockerfiles
2. Start all containers
3. Initialize the database
4. Connect all services

### Step 5: Verify Deployment

```bash
# Check all services are running
docker-compose ps

# View logs
docker-compose logs -f

# Test backend
curl http://localhost:8080/api/health
```

### Step 6: Access Application

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **Login:** username `admin`, password `password123`

---

## Detailed Step-by-Step Deployment

### 1. Verify Docker Installation

```bash
# Check Docker version
docker --version

# Check Docker Compose version
docker-compose --version

# Verify Docker daemon is running
docker info
```

### 2. Prepare Environment

```bash
# Navigate to project
cd CEMS

# Create .env file from template
cp env.example .env

# Edit .env (use any text editor)
# Windows: notepad .env
# Linux/Mac: nano .env or vim .env
```

**Minimum required changes in `.env`:**
```env
POSTGRES_PASSWORD=YourSecurePassword123!
JWT_SECRET=your-256-bit-secret-key-here
ENCRYPTION_KEY=your-32-byte-encryption-key
```

### 3. Build Docker Images

#### Option A: Build All Services at Once (Recommended)

```bash
docker-compose build
```

This builds:
- Backend (Java Spring Boot)
- Frontend (Nginx)
- Python Face Recognition Service
- Python Audio Analysis Service
- Python Proctoring Service

#### Option B: Build Individual Services

```bash
# Build backend
docker-compose build backend

# Build frontend
docker-compose build frontend

# Build Python services
docker-compose build python_face python_audio python_proctoring
```

### 4. Start Services

```bash
# Start all services in detached mode
docker-compose up -d

# Or build and start in one command
docker-compose up -d --build
```

### 5. Monitor Deployment

```bash
# Watch all logs
docker-compose logs -f

# Watch specific service
docker-compose logs -f backend
docker-compose logs -f postgres

# Check service status
docker-compose ps
```

### 6. Wait for Services to Be Ready

Services need time to start:
- **PostgreSQL:** ~10-15 seconds
- **Python Services:** ~15-20 seconds
- **Backend:** ~30-40 seconds (needs database)
- **Frontend:** ~5 seconds

**Total wait time:** ~60 seconds

### 7. Verify Services

```bash
# Test backend health
curl http://localhost:8080/api/health

# Test Python services
curl http://localhost:5000/health
curl http://localhost:5001/health
curl http://localhost:5002/health

# Test frontend
curl http://localhost:3000
```

### 8. Access Application

Open your browser:
- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api

**Default Login:**
- **Admin:** username `admin`, password `password123`
- **Student:** matric `ENG/2019/001`, password `password123`

⚠️ **Change default passwords immediately!**

---

## Dockerfile Details

### Backend Dockerfile (`backend-java/Dockerfile`)

**Multi-stage build:**
1. **Build stage:** Uses Maven to compile Java code
2. **Runtime stage:** Uses smaller JRE image

**Features:**
- Optimized image size
- Layer caching for faster rebuilds
- Health checks included
- Auto-creates uploads and logs directories

### Frontend Dockerfile (`Dockerfile.frontend`)

**Features:**
- Nginx Alpine (lightweight)
- Static file serving
- Health checks
- Custom nginx configuration

### Python Services Dockerfiles

**Location:** `python-services/*/Dockerfile`

**Features:**
- Python 3.9 slim base
- System dependencies included
- Health checks configured
- Production-ready

---

## Common Operations

### Start Services
```bash
docker-compose up -d
```

### Stop Services
```bash
docker-compose stop
```

### Restart Services
```bash
docker-compose restart
```

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
docker-compose logs -f postgres
```

### Rebuild After Code Changes
```bash
# Rebuild and restart
docker-compose up -d --build

# Rebuild specific service
docker-compose build backend
docker-compose up -d backend
```

### Stop and Remove Everything
```bash
# Stop and remove containers
docker-compose down

# Stop and remove containers + volumes (⚠️ deletes data!)
docker-compose down -v
```

### Execute Commands in Containers
```bash
# Access backend container
docker-compose exec backend bash

# Access database
docker-compose exec postgres psql -U cems_user -d cems_db

# Run command
docker-compose exec backend ls -la
```

---

## Troubleshooting

### Services Won't Start

```bash
# Check logs
docker-compose logs -f

# Check specific service
docker-compose logs -f backend

# Check Docker resources
docker stats
```

### Port Already in Use

```bash
# Find what's using the port
# Windows:
netstat -ano | findstr :8080

# Linux/Mac:
lsof -i :8080

# Change port in docker-compose.yml if needed
```

### Database Connection Issues

```bash
# Check database is running
docker-compose ps postgres

# Test connection
docker-compose exec postgres pg_isready -U cems_user

# View database logs
docker-compose logs postgres

# Check environment variables
docker-compose exec backend env | grep DATASOURCE
```

### Build Failures

```bash
# Clean build (no cache)
docker-compose build --no-cache

# Build specific service
docker-compose build --no-cache backend

# Check Dockerfile syntax
docker build -t test -f backend-java/Dockerfile backend-java/
```

### Out of Memory

```bash
# Check memory usage
docker stats

# Increase Docker Desktop memory:
# Settings → Resources → Memory (8 GB minimum)
```

### Reset Everything

```bash
# Stop and remove everything
docker-compose down -v

# Remove all images
docker-compose down --rmi all

# Clean Docker system
docker system prune -a

# Start fresh
docker-compose up -d --build
```

---

## Production Deployment

### Use Production Configuration

```bash
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d
```

This applies:
- Resource limits
- Production database settings
- Optimized configurations
- Enhanced security

### Environment Variables for Production

Update `.env`:
```env
POSTGRES_PASSWORD=<strong-production-password>
JWT_SECRET=<generated-secure-key>
ENCRYPTION_KEY=<generated-secure-key>
BACKEND_URL=https://api.yourdomain.com
FRONTEND_URL=https://yourdomain.com
```

### SSL/TLS Setup

Use Nginx reverse proxy with Let's Encrypt:
```bash
# Install Nginx and Certbot
apt install nginx certbot python3-certbot-nginx

# Get SSL certificate
certbot --nginx -d yourdomain.com
```

---

## Service Architecture

```
┌─────────────────────────────────────┐
│     Docker Network (cems_network)   │
│                                     │
│  ┌──────────┐  ┌──────────┐        │
│  │ Frontend │  │ Backend  │        │
│  │ :3000    │  │ :8080    │        │
│  └──────────┘  └────┬─────┘        │
│                     │              │
│  ┌──────────┐  ┌───▼──────────┐   │
│  │ Python   │  │  PostgreSQL  │   │
│  │ Services │  │   :5432      │   │
│  │ :5000-02 │  └──────────────┘   │
│  └──────────┘                      │
└─────────────────────────────────────┘
```

### Service Ports

| Service | Container Port | External Port | URL |
|---------|---------------|---------------|-----|
| Frontend | 80 | 3000 | http://localhost:3000 |
| Backend | 8080 | 8080 | http://localhost:8080 |
| PostgreSQL | 5432 | 5432 | localhost:5432 |
| Face Service | 5000 | 5000 | http://localhost:5000 |
| Audio Service | 5001 | 5001 | http://localhost:5001 |
| Proctoring | 5002 | 5002 | http://localhost:5002 |

---

## Quick Reference Commands

```bash
# Deploy everything
docker-compose up -d --build

# View status
docker-compose ps

# View logs
docker-compose logs -f

# Restart
docker-compose restart

# Stop
docker-compose stop

# Remove
docker-compose down

# Rebuild
docker-compose build

# Production
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d
```

---

## Next Steps

1. ✅ Deploy using Docker Compose
2. ✅ Verify all services are running
3. ✅ Test application functionality
4. ✅ Change default passwords
5. ✅ Configure production settings
6. ✅ Set up monitoring
7. ✅ Configure backups
8. ✅ Go live!

---

**Your CEMS system is now deployed using Docker! 🚀**

For more details, see:
- `DOCKER_QUICKSTART.md` - Quick reference
- `docs/DOCKER_DEPLOYMENT.md` - Complete guide
- `README_DOCKER.md` - Docker reference
