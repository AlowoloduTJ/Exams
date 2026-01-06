# ⚡ Deploy CEMS with Docker - NOW!

## 🚀 3 Commands to Deploy

### 1. Prepare Environment
```bash
cd CEMS
cp env.example .env
```

### 2. Deploy
```bash
docker-compose up -d --build
```

### 3. Access
Open browser: **http://localhost:3000**

---

## ✅ That's It!

Your CEMS system is now running:
- ✅ Frontend: http://localhost:3000
- ✅ Backend: http://localhost:8080/api
- ✅ Login: admin / password123

---

## 📋 Check Status

```bash
# View running services
docker-compose ps

# View logs
docker-compose logs -f
```

---

## 🛑 Stop Services

```bash
docker-compose stop
```

---

**Need help?** See `DEPLOY_WITH_DOCKER.md` for detailed guide.
