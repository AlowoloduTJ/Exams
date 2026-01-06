# CEMS Docker Deployment - Quick Reference

## 🚀 Fastest Deployment Method

Deploy the entire CEMS system in 5 minutes using Docker!

## Quick Start

```bash
# 1. Clone repository
git clone YOUR_REPO_URL
cd CEMS

# 2. Configure environment
cp .env.example .env
# Edit .env with your passwords and secrets

# 3. Deploy
docker-compose up -d

# 4. Access
# Frontend: http://localhost:3000
# Backend: http://localhost:8080/api
```

## Automated Deployment

**Linux/Mac:**
```bash
bash scripts/docker-deploy.sh
```

**Windows:**
```bash
scripts\docker-deploy.bat
```

## What Gets Deployed

- ✅ PostgreSQL Database (with auto-initialization)
- ✅ Java Spring Boot Backend
- ✅ 3 Python Microservices (Face, Audio, Proctoring)
- ✅ Frontend (Nginx serving static files)
- ✅ All services connected and ready

## Services

| Service | Port | URL |
|---------|------|-----|
| Frontend | 3000 | http://localhost:3000 |
| Backend API | 8080 | http://localhost:8080/api |
| Face Recognition | 5000 | http://localhost:5000 |
| Audio Analysis | 5001 | http://localhost:5001 |
| Proctoring | 5002 | http://localhost:5002 |
| PostgreSQL | 5432 | localhost:5432 |

## Useful Commands

```bash
# Start all services
docker-compose up -d

# Stop all services
docker-compose stop

# View logs
docker-compose logs -f

# Restart a service
docker-compose restart backend

# Check status
docker-compose ps

# Rebuild after code changes
docker-compose build && docker-compose up -d
```

## Default Credentials

**⚠️ Change these immediately after deployment!**

- Admin: username `admin`, password `password123`
- Student: matric `ENG/2019/001`, password `password123`

## Documentation

- **Quick Start:** See `DOCKER_QUICKSTART.md`
- **Detailed Guide:** See `docs/DOCKER_DEPLOYMENT.md`
- **Production:** See `docker-compose.prod.yml` and production notes

## Troubleshooting

**Services won't start?**
```bash
docker-compose logs -f
```

**Port in use?**
- Change ports in `docker-compose.yml`
- Or stop conflicting services

**Need help?**
- Check logs: `docker-compose logs -f [service-name]`
- See `docs/DOCKER_DEPLOYMENT.md` for detailed troubleshooting

---

**That's it! Your CEMS system is now running in Docker! 🎉**
