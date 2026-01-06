# CEMS Docker Quick Start Guide

## 🚀 Deploy in 5 Minutes

### Prerequisites
- Docker Desktop installed ([Download](https://docs.docker.com/get-docker/))
- 8 GB RAM available
- 10 GB free disk space

### Step 1: Clone Repository
```bash
git clone YOUR_REPO_URL
cd CEMS
```

### Step 2: Configure Environment
```bash
# Copy example environment file
cp .env.example .env

# Edit .env file (use any text editor)
# Update passwords and secrets
nano .env  # or notepad .env on Windows
```

**Minimum required changes in `.env`:**
- `POSTGRES_PASSWORD` - Change to secure password
- `JWT_SECRET` - Generate with: `openssl rand -hex 32`
- `ENCRYPTION_KEY` - Generate with: `openssl rand -hex 32`

### Step 3: Deploy

**Linux/Mac:**
```bash
bash scripts/docker-deploy.sh
```

**Windows:**
```bash
scripts\docker-deploy.bat
```

**Or manually:**
```bash
docker-compose up -d
```

### Step 4: Verify

Wait 30-60 seconds for services to start, then:

```bash
# Check status
docker-compose ps

# View logs
docker-compose logs -f

# Test backend
curl http://localhost:8080/api/health
```

### Step 5: Access

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **Login:** username `admin`, password `password123`

---

## Common Commands

### Start Services
```bash
docker-compose up -d
```

### Stop Services
```bash
docker-compose stop
```

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f backend
```

### Restart Service
```bash
docker-compose restart backend
```

### Rebuild After Code Changes
```bash
docker-compose build
docker-compose up -d
```

### Stop and Remove Everything
```bash
docker-compose down
```

### Stop and Remove with Volumes (⚠️ Deletes data!)
```bash
docker-compose down -v
```

---

## Troubleshooting

### Port Already in Use
**Windows:**
```cmd
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Linux/Mac:**
```bash
lsof -i :8080
kill -9 <PID>
```

### Services Won't Start
```bash
# Check logs
docker-compose logs backend
docker-compose logs postgres

# Check Docker resources
docker stats

# Restart Docker Desktop (Windows/Mac)
```

### Database Connection Failed
```bash
# Check database is running
docker-compose ps postgres

# Test connection
docker-compose exec postgres pg_isready -U cems_user

# View database logs
docker-compose logs postgres
```

### Out of Memory
- Increase Docker Desktop memory: Settings → Resources → Memory (8 GB minimum)
- Close other applications
- Restart Docker Desktop

---

## Production Deployment

### 1. Update .env for Production
```env
POSTGRES_PASSWORD=<strong-production-password>
JWT_SECRET=<generated-secure-key>
ENCRYPTION_KEY=<generated-secure-key>
BACKEND_URL=https://api.yourdomain.com
FRONTEND_URL=https://yourdomain.com
```

### 2. Set Up SSL/TLS
Use Nginx reverse proxy with Let's Encrypt:
```bash
# Install Nginx and Certbot
apt install nginx certbot python3-certbot-nginx

# Get certificate
certbot --nginx -d yourdomain.com
```

### 3. Configure Firewall
```bash
# Allow only necessary ports
ufw allow 80/tcp
ufw allow 443/tcp
ufw enable
```

### 4. Set Up Backups
```bash
# Automated backup script
bash scripts/backup.sh

# Schedule with cron (daily at 2 AM)
0 2 * * * cd /path/to/CEMS && bash scripts/backup.sh
```

---

## Architecture

```
┌─────────────────────────────────────────┐
│         Docker Network                  │
│                                         │
│  ┌──────────┐  ┌──────────┐  ┌──────┐ │
│  │ Frontend │  │ Backend  │  │ Python│ │
│  │ :3000    │  │ :8080    │  │ :5000 │ │
│  └────┬─────┘  └────┬─────┘  └──────┘ │
│       │             │                  │
│       └─────────────┼──────────────────┘
│                     │                  │
│              ┌──────▼──────┐           │
│              │  PostgreSQL │           │
│              │   :5432     │           │
│              └─────────────┘           │
└─────────────────────────────────────────┘
```

---

## Service URLs

| Service | Internal URL | External URL |
|---------|-------------|--------------|
| Frontend | - | http://localhost:3000 |
| Backend | http://backend:8080 | http://localhost:8080 |
| PostgreSQL | postgres:5432 | localhost:5432 |
| Face Service | http://python_face:5000 | http://localhost:5000 |
| Audio Service | http://python_audio:5001 | http://localhost:5001 |
| Proctoring | http://python_proctoring:5002 | http://localhost:5002 |

---

## Next Steps

1. ✅ Deploy with Docker Compose
2. ✅ Test all features
3. ✅ Change default passwords
4. ✅ Configure production settings
5. ✅ Set up monitoring
6. ✅ Configure backups
7. ✅ Set up SSL/TLS
8. ✅ Go live!

For detailed information, see `docs/DOCKER_DEPLOYMENT.md`
