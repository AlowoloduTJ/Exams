# 🚀 CEMS - Start Deployment Here

## ⚡ Fastest Way to Deploy

### Option 1: Automated Deployment (Recommended)

**Windows:**
```cmd
cd CEMS
copy env.example .env
REM Edit .env file with your settings
scripts\docker-deploy.bat
```

**Linux/Mac:**
```bash
cd CEMS
cp env.example .env
# Edit .env file with your settings
bash scripts/docker-deploy.sh
```

### Option 2: Manual Deployment

```bash
cd CEMS
cp env.example .env
# Edit .env file
docker-compose up -d
```

---

## 📋 What You Need

1. **Docker Desktop** installed ([Download](https://docs.docker.com/get-docker/))
2. **8 GB RAM** available
3. **10 GB** free disk space
4. **5 minutes** of your time

---

## ✅ After Deployment

Access your application:
- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api

Default login:
- **Admin:** username `admin`, password `password123`
- **Student:** matric `ENG/2019/001`, password `password123`

⚠️ **Change passwords immediately!**

---

## 📚 Documentation

- **Ultra Quick Start:** `DEPLOY_NOW.md`
- **Quick Start Guide:** `DOCKER_QUICKSTART.md`
- **Complete Guide:** `docs/DOCKER_DEPLOYMENT.md`
- **Docker Reference:** `README_DOCKER.md`

---

## 🆘 Need Help?

- **Services won't start?** See `docs/DOCKER_DEPLOYMENT.md` → Troubleshooting
- **Port conflicts?** Change ports in `docker-compose.yml`
- **Check logs:** `docker-compose logs -f`

---

**Ready? Run the deployment script and you're done! 🎉**
