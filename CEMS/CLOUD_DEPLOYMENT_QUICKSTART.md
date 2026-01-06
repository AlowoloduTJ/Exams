# CEMS Cloud Deployment Quick Start

## Choose Your Platform

### 🚀 Quickest: DigitalOcean (Recommended for Beginners)

**Time:** 30 minutes  
**Cost:** ~$25-50/month  
**Difficulty:** Easy

```bash
# 1. Create DigitalOcean account and database
# 2. Create a Droplet with Docker
# 3. SSH into droplet and run:
git clone YOUR_REPO_URL
cd CEMS
bash scripts/digitalocean-deploy.sh
```

**Full Guide:** See `docs/CLOUD_DEPLOYMENT.md` → Option 4

---

### ☁️ Most Popular: AWS

**Time:** 2-3 hours  
**Cost:** ~$50-200/month  
**Difficulty:** Medium

```bash
# 1. Set up AWS account and configure AWS CLI
# 2. Create RDS PostgreSQL database
# 3. Create ECR repositories
# 4. Build and push images:
bash scripts/aws-deploy.sh

# 5. Create ECS cluster and services (via Console or CLI)
```

**Full Guide:** See `docs/CLOUD_DEPLOYMENT.md` → Option 1

---

### 🔵 Enterprise: Azure

**Time:** 2-3 hours  
**Cost:** ~$60-250/month  
**Difficulty:** Medium

```bash
# 1. Set up Azure account and login
az login

# 2. Create resource group and database
# 3. Build and push images:
bash scripts/azure-deploy.sh

# 4. Create container instances or App Service
```

**Full Guide:** See `docs/CLOUD_DEPLOYMENT.md` → Option 2

---

### 🌐 Modern: Google Cloud

**Time:** 2-3 hours  
**Cost:** ~$50-200/month  
**Difficulty:** Medium

```bash
# 1. Set up GCP project
gcloud config set project YOUR_PROJECT_ID

# 2. Build and push images:
bash scripts/gcp-deploy.sh

# 3. Create Cloud SQL and deploy to Cloud Run
```

**Full Guide:** See `docs/CLOUD_DEPLOYMENT.md` → Option 3

---

## Recommended: Start with DigitalOcean

### Why DigitalOcean?
1. ✅ Simplest setup (uses Docker Compose)
2. ✅ Best documentation for beginners
3. ✅ Cost-effective ($25-50/month)
4. ✅ Good performance for small-medium scale
5. ✅ Easy to scale later

### DigitalOcean Step-by-Step

#### 1. Create Account and Database (5 minutes)
1. Sign up at https://digitalocean.com
2. Go to Databases → Create Database
3. Choose PostgreSQL 14
4. Select Basic plan ($15/month)
5. Choose region
6. Create database
7. Note connection details

#### 2. Create Droplet (5 minutes)
1. Go to Droplets → Create Droplet
2. Choose: Docker on Ubuntu 22.04
3. Size: 4 GB RAM / 2 vCPUs ($24/month)
4. Region: Same as database
5. Add SSH key
6. Create Droplet

#### 3. Deploy Application (20 minutes)

```bash
# SSH into droplet
ssh root@YOUR_DROPLET_IP

# Clone repository
git clone YOUR_REPO_URL
cd CEMS

# Run deployment script
bash scripts/digitalocean-deploy.sh

# Follow prompts to:
# - Update .env file with database credentials
# - Update docker-compose.yml with database URL
```

#### 4. Configure Domain (Optional, 10 minutes)
```bash
# Point domain A record to droplet IP
# Then run:
certbot --nginx -d yourdomain.com
```

**Done!** Your application is live at `http://YOUR_DROPLET_IP` or `https://yourdomain.com`

---

## Migration Path

Start simple, scale later:

1. **Start:** DigitalOcean (simple, cost-effective)
2. **Scale:** AWS/Azure/GCP (when you need more features)
3. **Enterprise:** Multi-region, high availability

---

## Quick Comparison

| Platform | Setup Time | Monthly Cost | Best For |
|----------|-----------|--------------|----------|
| DigitalOcean | 30 min | $25-50 | Beginners, small-medium |
| AWS | 2-3 hours | $50-200 | Enterprise, scalable |
| Azure | 2-3 hours | $60-250 | Microsoft ecosystem |
| GCP | 2-3 hours | $50-200 | Modern, container-focused |

---

## Need Help?

- **Detailed Guides:** See `docs/CLOUD_DEPLOYMENT.md`
- **Troubleshooting:** Check logs with `docker-compose logs`
- **Support:** Refer to platform documentation

---

## Next Steps After Deployment

1. ✅ Test all features
2. ✅ Set up monitoring
3. ✅ Configure backups
4. ✅ Set up SSL certificate
5. ✅ Configure domain name
6. ✅ Review security settings
7. ✅ Set up alerts
8. ✅ Document your deployment
