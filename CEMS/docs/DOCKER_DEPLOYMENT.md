# CEMS Docker Deployment Guide

## Overview

This guide covers deploying CEMS using Docker and Docker Compose. This is the **easiest and fastest** way to deploy CEMS.

## Prerequisites

### Required Software
- **Docker** 20.10+ ([Install Docker](https://docs.docker.com/get-docker/))
- **Docker Compose** 2.0+ (usually included with Docker Desktop)
- **Git** (to clone repository)
- **8 GB RAM minimum** (16 GB recommended)
- **10 GB free disk space**

### Verify Installation

```bash
# Check Docker
docker --version
# Should show: Docker version 20.10.x or higher

# Check Docker Compose
docker-compose --version
# Should show: Docker Compose version v2.x.x
```

## Quick Start (5 Minutes)

### Step 1: Clone Repository

```bash
git clone YOUR_REPO_URL
cd CEMS
```

### Step 2: Configure Environment

Create a `.env` file in the CEMS root directory:

```bash
# Copy example env file
cp .env.example .env

# Or create manually
nano .env  # or use any text editor
```

Add these variables:

```env
# Database Configuration
POSTGRES_DB=cems_db
POSTGRES_USER=cems_user
POSTGRES_PASSWORD=your_secure_password_here

# Backend Configuration
JWT_SECRET=your_jwt_secret_minimum_256_bits_change_this
ENCRYPTION_KEY=your_32_byte_encryption_key_here

# Email Configuration
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your_email@gmail.com
SMTP_PASSWORD=your_app_password

# Application URLs
BACKEND_URL=http://localhost:8080
FRONTEND_URL=http://localhost:3000
```

### Step 3: Build and Start Services

```bash
# Build all images
docker-compose build

# Start all services
docker-compose up -d

# Check status
docker-compose ps

# View logs
docker-compose logs -f
```

### Step 4: Initialize Database

```bash
# Wait for database to be ready (30 seconds)
sleep 30

# Run database migrations
docker-compose exec backend psql -U cems_user -d cems_db -f /app/database/schema.sql

# Load seed data
docker-compose exec backend psql -U cems_user -d cems_db -f /app/database/seed_data.sql
docker-compose exec backend psql -U cems_user -d cems_db -f /app/database/sample_questions.sql
```

Or run all at once:

```bash
docker-compose exec postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/01-schema.sql
docker-compose exec postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/02-seed_data.sql
docker-compose exec postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/03-sample_questions.sql
```

### Step 5: Access Application

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **Python Services:**
  - Face Recognition: http://localhost:5000
  - Audio Analysis: http://localhost:5001
  - Proctoring: http://localhost:5002

**Default Login:**
- **Admin:** username `admin`, password `password123`
- **Student:** matric `ENG/2019/001`, password `password123`

⚠️ **Change default passwords immediately!**

---

## Detailed Deployment Steps

### Step 1: Environment Setup

#### Create `.env` File

```bash
cat > .env << 'EOF'
# Database
POSTGRES_DB=cems_db
POSTGRES_USER=cems_user
POSTGRES_PASSWORD=ChangeThisSecurePassword123!

# JWT Secret (generate a secure 256-bit key)
JWT_SECRET=your-very-secure-jwt-secret-key-minimum-256-bits-long-change-this-in-production

# Encryption Key (32 bytes)
ENCRYPTION_KEY=your-32-byte-encryption-key-here

# Email Configuration
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email@gmail.com
SMTP_PASSWORD=your-app-password

# Application URLs
BACKEND_URL=http://localhost:8080
FRONTEND_URL=http://localhost:3000

# Python Services
PYTHON_FACE_URL=http://python_face:5000
PYTHON_AUDIO_URL=http://python_audio:5001
PYTHON_PROCTORING_URL=http://python_proctoring:5002
EOF
```

#### Generate Secure Keys

```bash
# Generate JWT Secret (256 bits = 32 bytes = 64 hex characters)
openssl rand -hex 32

# Generate Encryption Key (32 bytes = 64 hex characters)
openssl rand -hex 32
```

### Step 2: Build Docker Images

```bash
# Build all services
docker-compose build

# Or build specific service
docker-compose build backend
docker-compose build python_face
```

### Step 3: Start Services

```bash
# Start all services in detached mode
docker-compose up -d

# Or start specific services
docker-compose up -d postgres backend frontend
```

### Step 4: Verify Services

```bash
# Check all containers are running
docker-compose ps

# Should show all services as "Up"
# postgres, backend, frontend, python_face, python_audio, python_proctoring
```

### Step 5: Check Logs

```bash
# View all logs
docker-compose logs -f

# View specific service logs
docker-compose logs -f backend
docker-compose logs -f postgres
docker-compose logs -f python_face

# View last 100 lines
docker-compose logs --tail=100 backend
```

### Step 6: Initialize Database

The database should auto-initialize via the scripts in `/docker-entrypoint-initdb.d/`. If not:

```bash
# Wait for postgres to be ready
until docker-compose exec postgres pg_isready -U cems_user; do
  echo "Waiting for database..."
  sleep 2
done

# Run schema
docker-compose exec -T postgres psql -U cems_user -d cems_db < database/schema.sql

# Load seed data
docker-compose exec -T postgres psql -U cems_user -d cems_db < database/seed_data.sql

# Load sample questions
docker-compose exec -T postgres psql -U cems_user -d cems_db < database/sample_questions.sql
```

### Step 7: Access Application

Open your browser and navigate to:
- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **Health Check:** http://localhost:8080/api/health

---

## Docker Compose Configuration

### Services Overview

The `docker-compose.yml` includes:

1. **postgres** - PostgreSQL database
2. **backend** - Java Spring Boot application
3. **frontend** - Nginx serving static files
4. **python_face** - Face recognition service
5. **python_audio** - Audio analysis service
6. **python_proctoring** - Proctoring service

### Ports

| Service | Port | Access |
|---------|------|--------|
| Frontend | 3000 | http://localhost:3000 |
| Backend | 8080 | http://localhost:8080 |
| PostgreSQL | 5432 | localhost:5432 |
| Python Face | 5000 | http://localhost:5000 |
| Python Audio | 5001 | http://localhost:5001 |
| Python Proctoring | 5002 | http://localhost:5002 |

### Volumes

- `postgres_data` - Database persistent storage
- `./uploads` - Uploaded files
- `./logs` - Application logs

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

### Stop and Remove Containers

```bash
docker-compose down
```

### Restart Service

```bash
docker-compose restart backend
```

### View Logs

```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend

# Last 100 lines
docker-compose logs --tail=100
```

### Execute Commands

```bash
# Access backend container shell
docker-compose exec backend bash

# Access database
docker-compose exec postgres psql -U cems_user -d cems_db

# Run command in container
docker-compose exec backend ls -la
```

### Rebuild Services

```bash
# Rebuild all
docker-compose build --no-cache

# Rebuild specific service
docker-compose build --no-cache backend
```

### Update Services

```bash
# Pull latest code
git pull

# Rebuild and restart
docker-compose build
docker-compose up -d
```

---

## Production Deployment

### Production Checklist

- [ ] Change all default passwords
- [ ] Generate secure JWT secret
- [ ] Generate secure encryption key
- [ ] Configure production database
- [ ] Set up SSL/TLS certificates
- [ ] Configure domain names
- [ ] Set up backups
- [ ] Configure monitoring
- [ ] Set up log rotation
- [ ] Configure firewall rules
- [ ] Review security settings

### Production Environment Variables

Update `.env` file for production:

```env
# Use strong passwords
POSTGRES_PASSWORD=very_secure_production_password

# Use generated secrets
JWT_SECRET=<generate-with-openssl-rand-hex-32>
ENCRYPTION_KEY=<generate-with-openssl-rand-hex-32>

# Production database (if external)
DATASOURCE_URL=jdbc:postgresql://your-production-db:5432/cems_db

# Production URLs
BACKEND_URL=https://api.yourdomain.com
FRONTEND_URL=https://yourdomain.com

# Production email
SMTP_HOST=smtp.yourdomain.com
SMTP_USERNAME=noreply@yourdomain.com
```

### Production docker-compose.yml

Consider using `docker-compose.prod.yml`:

```bash
# Use production override
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d
```

### SSL/TLS Setup

#### Option 1: Nginx Reverse Proxy with Let's Encrypt

```bash
# Install Nginx and Certbot
apt install nginx certbot python3-certbot-nginx

# Get SSL certificate
certbot --nginx -d yourdomain.com

# Update nginx.conf to use SSL
```

#### Option 2: Traefik (Automatic SSL)

Add Traefik to docker-compose.yml for automatic SSL.

### Backup Strategy

#### Automated Backup Script

```bash
# Run backup script
bash scripts/backup.sh

# Or manually
docker-compose exec postgres pg_dump -U cems_user cems_db > backup_$(date +%Y%m%d).sql
```

#### Scheduled Backups (Cron)

```bash
# Add to crontab
0 2 * * * cd /path/to/CEMS && bash scripts/backup.sh
```

---

## Troubleshooting

### Service Won't Start

```bash
# Check logs
docker-compose logs service-name

# Check container status
docker-compose ps

# Check resource usage
docker stats
```

### Database Connection Issues

```bash
# Check database is running
docker-compose ps postgres

# Test connection
docker-compose exec postgres pg_isready -U cems_user

# Check database logs
docker-compose logs postgres
```

### Port Already in Use

```bash
# Find what's using the port
# Windows
netstat -ano | findstr :8080

# Linux/Mac
lsof -i :8080

# Change port in docker-compose.yml
```

### Out of Memory

```bash
# Check memory usage
docker stats

# Increase Docker memory limit
# Docker Desktop: Settings → Resources → Memory
```

### Reset Everything

```bash
# Stop and remove all containers, volumes
docker-compose down -v

# Remove all images
docker-compose down --rmi all

# Start fresh
docker-compose build
docker-compose up -d
```

---

## Health Checks

### Manual Health Checks

```bash
# Backend health
curl http://localhost:8080/api/health

# Python services
curl http://localhost:5000/health
curl http://localhost:5001/health
curl http://localhost:5002/health

# Database
docker-compose exec postgres pg_isready -U cems_user
```

### Automated Monitoring

Set up monitoring with:
- **Prometheus + Grafana**
- **Docker Healthchecks**
- **Uptime monitoring services**

---

## Scaling

### Scale Services

```bash
# Scale backend (run multiple instances)
docker-compose up -d --scale backend=3

# Note: Requires load balancer configuration
```

### Resource Limits

Update `docker-compose.yml` to set resource limits:

```yaml
services:
  backend:
    deploy:
      resources:
        limits:
          cpus: '2'
          memory: 2G
        reservations:
          cpus: '1'
          memory: 1G
```

---

## Maintenance

### Update Application

```bash
# Pull latest code
git pull

# Rebuild images
docker-compose build

# Restart services
docker-compose up -d

# Run database migrations if needed
docker-compose exec backend <migration-command>
```

### View Resource Usage

```bash
# Real-time stats
docker stats

# Disk usage
docker system df
```

### Clean Up

```bash
# Remove unused containers, networks, images
docker system prune

# Remove volumes (careful - deletes data!)
docker volume prune
```

---

## Security Best Practices

1. **Never commit `.env` file** - Add to `.gitignore`
2. **Use strong passwords** - Generate with tools
3. **Regular updates** - Keep images updated
4. **Network isolation** - Use Docker networks
5. **Limit resources** - Set memory/CPU limits
6. **Regular backups** - Automate backup process
7. **Monitor logs** - Watch for security issues
8. **SSL/TLS** - Always use HTTPS in production

---

## Support

### Common Issues

- **Port conflicts:** Change ports in docker-compose.yml
- **Memory issues:** Increase Docker memory allocation
- **Database connection:** Check credentials and network
- **Build failures:** Check Dockerfile syntax and dependencies

### Getting Help

1. Check logs: `docker-compose logs -f`
2. Review documentation: `docs/` folder
3. Check GitHub issues (if public repo)
4. Platform-specific documentation

---

## Quick Reference

```bash
# Start all services
docker-compose up -d

# Stop all services
docker-compose stop

# View logs
docker-compose logs -f

# Restart service
docker-compose restart backend

# Execute command
docker-compose exec backend bash

# Rebuild
docker-compose build

# Remove everything
docker-compose down -v
```

---

## Next Steps

1. ✅ Deploy using Docker Compose
2. ✅ Test all features
3. ✅ Configure production settings
4. ✅ Set up monitoring
5. ✅ Configure backups
6. ✅ Set up SSL/TLS
7. ✅ Go live!

Your CEMS system is now running in Docker! 🚀
