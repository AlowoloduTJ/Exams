# 🚀 Deploy CEMS Now - Docker Quick Start

## ⚡ 3-Step Deployment

### Step 1: Prepare (2 minutes)

```bash
# Navigate to project
cd CEMS

# Create environment file
# Windows:
copy .env.example .env

# Linux/Mac:
cp .env.example .env
```

**Edit `.env` file - Update these minimum:**
- `POSTGRES_PASSWORD` - Change to secure password
- `JWT_SECRET` - Can use default for testing
- `ENCRYPTION_KEY` - Can use default for testing

### Step 2: Deploy (3 minutes)

**Windows:**
```cmd
docker-compose up -d
```

**Linux/Mac:**
```bash
docker-compose up -d
```

**Or use automated script:**
```bash
# Linux/Mac
bash scripts/docker-deploy.sh

# Windows
scripts\docker-deploy.bat
```

### Step 3: Access (immediately)

- **Frontend:** http://localhost:3000
- **Backend:** http://localhost:8080/api
- **Login:** admin / password123

---

## ✅ Verify Deployment

```bash
# Check all services are running
docker-compose ps

# View logs
docker-compose logs -f

# Test backend
curl http://localhost:8080/api/health
```

---

## 🛠️ Common Commands

```bash
# Start
docker-compose up -d

# Stop
docker-compose stop

# Restart
docker-compose restart

# View logs
docker-compose logs -f

# Rebuild
docker-compose build

# Remove everything
docker-compose down
```

---

## 📚 More Information

- **Quick Start:** `DOCKER_QUICKSTART.md`
- **Detailed Guide:** `docs/DOCKER_DEPLOYMENT.md`
- **Troubleshooting:** See deployment guide

---

**That's it! Your CEMS system is now running! 🎉**
