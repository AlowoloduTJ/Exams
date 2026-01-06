# CEMS Cloud Deployment Guide

## Overview

This guide covers deploying CEMS to major cloud platforms. CEMS requires:
- Java Spring Boot backend
- PostgreSQL database
- Python microservices (3 services)
- Frontend (static files)
- Docker support

## Deployment Options

### Option 1: AWS (Amazon Web Services) - Recommended
### Option 2: Azure (Microsoft Azure)
### Option 3: Google Cloud Platform (GCP)
### Option 4: DigitalOcean (Simplified)

---

## Option 1: AWS Deployment

### Architecture Overview
```
Internet
   ↓
Route 53 (DNS) / CloudFront (CDN)
   ↓
Application Load Balancer (ALB)
   ↓
┌─────────────────────────────────┐
│  ECS/Fargate or EC2            │
│  - Backend (Java)               │
│  - Python Services              │
│  - Frontend (Nginx)             │
└─────────────────────────────────┘
   ↓
RDS PostgreSQL (Multi-AZ)
```

### Step-by-Step AWS Deployment

#### 1. Prerequisites
- AWS Account
- AWS CLI installed and configured
- Docker installed locally
- Domain name (optional)

#### 2. Set Up RDS PostgreSQL Database

```bash
# Create RDS instance via AWS Console or CLI
aws rds create-db-instance \
  --db-instance-identifier cems-db \
  --db-instance-class db.t3.medium \
  --engine postgres \
  --master-username cems_user \
  --master-user-password YOUR_SECURE_PASSWORD \
  --allocated-storage 20 \
  --vpc-security-group-ids sg-xxxxx \
  --db-subnet-group-name default \
  --backup-retention-period 7 \
  --multi-az
```

**Via AWS Console:**
1. Go to RDS → Create Database
2. Choose PostgreSQL
3. Template: Production
4. DB Instance: db.t3.medium (or larger)
5. Storage: 20 GB+
6. Master username: `cems_user`
7. Master password: Set secure password
8. VPC: Default or create new
9. Enable Multi-AZ for production
10. Create database

**Security Group Rules:**
- Type: PostgreSQL
- Port: 5432
- Source: Your application security group

#### 3. Create ECR Repository for Docker Images

```bash
# Create repositories
aws ecr create-repository --repository-name cems-backend
aws ecr create-repository --repository-name cems-python-face
aws ecr create-repository --repository-name cems-python-audio
aws ecr create-repository --repository-name cems-python-proctoring
aws ecr create-repository --repository-name cems-frontend
```

#### 4. Build and Push Docker Images

```bash
# Login to ECR
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com

# Build and push backend
cd backend-java
docker build -t cems-backend .
docker tag cems-backend:latest YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com/cems-backend:latest
docker push YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com/cems-backend:latest

# Build and push Python services
cd ../python-services/face_recognition
docker build -t cems-python-face .
docker tag cems-python-face:latest YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com/cems-python-face:latest
docker push YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com/cems-python-face:latest

# Repeat for audio and proctoring services
```

#### 5. Create ECS Cluster and Task Definition

**Create ECS Cluster:**
```bash
aws ecs create-cluster --cluster-name cems-cluster
```

**Create Task Definition (task-definition.json):**
```json
{
  "family": "cems-backend",
  "networkMode": "awsvpc",
  "requiresCompatibilities": ["FARGATE"],
  "cpu": "1024",
  "memory": "2048",
  "containerDefinitions": [
    {
      "name": "cems-backend",
      "image": "YOUR_ACCOUNT.dkr.ecr.us-east-1.amazonaws.com/cems-backend:latest",
      "portMappings": [
        {
          "containerPort": 8080,
          "protocol": "tcp"
        }
      ],
      "environment": [
        {
          "name": "SPRING_DATASOURCE_URL",
          "value": "jdbc:postgresql://YOUR_RDS_ENDPOINT:5432/cems_db"
        },
        {
          "name": "SPRING_DATASOURCE_USERNAME",
          "value": "cems_user"
        },
        {
          "name": "SPRING_DATASOURCE_PASSWORD",
          "value": "YOUR_DB_PASSWORD"
        }
      ],
      "logConfiguration": {
        "logDriver": "awslogs",
        "options": {
          "awslogs-group": "/ecs/cems-backend",
          "awslogs-region": "us-east-1",
          "awslogs-stream-prefix": "ecs"
        }
      }
    }
  ]
}
```

**Register Task Definition:**
```bash
aws ecs register-task-definition --cli-input-json file://task-definition.json
```

#### 6. Create Application Load Balancer

1. Go to EC2 → Load Balancers → Create Load Balancer
2. Choose Application Load Balancer
3. Configure:
   - Name: cems-alb
   - Scheme: Internet-facing
   - Listeners: HTTP (80), HTTPS (443)
   - VPC: Your VPC
   - Availability Zones: Select 2+
   - Security Groups: Allow HTTP (80), HTTPS (443)
   - Target Group: Create new (port 8080)

#### 7. Create ECS Service

```bash
aws ecs create-service \
  --cluster cems-cluster \
  --service-name cems-backend-service \
  --task-definition cems-backend \
  --desired-count 2 \
  --launch-type FARGATE \
  --network-configuration "awsvpcConfiguration={subnets=[subnet-xxx,subnet-yyy],securityGroups=[sg-xxx],assignPublicIp=ENABLED}" \
  --load-balancers "targetGroupArn=arn:aws:elasticloadbalancing:region:account:targetgroup/cems-tg/xxx,containerName=cems-backend,containerPort=8080"
```

#### 8. Set Up CloudFront for Frontend (Optional but Recommended)

1. Go to CloudFront → Create Distribution
2. Origin: S3 bucket with frontend files
3. Default Cache Behavior: Allow GET, HEAD
4. Viewer Protocol Policy: Redirect HTTP to HTTPS
5. SSL Certificate: Request or import certificate

#### 9. Configure Domain and SSL

1. Request SSL Certificate in Certificate Manager
2. Add Route 53 hosted zone for your domain
3. Create A record (Alias) pointing to CloudFront/ALB
4. Update DNS nameservers

#### 10. Environment Variables

Store sensitive data in AWS Secrets Manager or Systems Manager Parameter Store:

```bash
# Store database password
aws secretsmanager create-secret \
  --name cems/db/password \
  --secret-string "YOUR_DB_PASSWORD"

# Store JWT secret
aws secretsmanager create-secret \
  --name cems/jwt/secret \
  --secret-string "YOUR_JWT_SECRET"
```

Update task definition to reference secrets:
```json
"secrets": [
  {
    "name": "SPRING_DATASOURCE_PASSWORD",
    "valueFrom": "arn:aws:secretsmanager:region:account:secret:cems/db/password"
  }
]
```

---

## Option 2: Azure Deployment

### Architecture Overview
```
Internet
   ↓
Azure Front Door / Application Gateway
   ↓
Azure Container Instances (ACI) / App Service
   ↓
Azure Database for PostgreSQL
```

### Step-by-Step Azure Deployment

#### 1. Prerequisites
- Azure Account
- Azure CLI installed
- Docker installed

#### 2. Create Resource Group

```bash
az group create --name cems-rg --location eastus
```

#### 3. Create PostgreSQL Database

```bash
az postgres server create \
  --resource-group cems-rg \
  --name cems-postgres \
  --location eastus \
  --admin-user cems_user \
  --admin-password YOUR_SECURE_PASSWORD \
  --sku-name GP_Gen5_2 \
  --version 14 \
  --storage-size 20480

# Create database
az postgres db create \
  --resource-group cems-rg \
  --server-name cems-postgres \
  --name cems_db

# Configure firewall (allow Azure services)
az postgres server firewall-rule create \
  --resource-group cems-rg \
  --server cems-postgres \
  --name AllowAzureServices \
  --start-ip-address 0.0.0.0 \
  --end-ip-address 0.0.0.0
```

#### 4. Create Container Registry

```bash
az acr create --resource-group cems-rg --name cemsregistry --sku Basic

# Login
az acr login --name cemsregistry

# Build and push images
az acr build --registry cemsregistry --image cems-backend:latest backend-java/
az acr build --registry cemsregistry --image cems-python-face:latest python-services/face_recognition/
```

#### 5. Deploy to Container Instances

```bash
# Create container group
az container create \
  --resource-group cems-rg \
  --name cems-backend \
  --image cemsregistry.azurecr.io/cems-backend:latest \
  --registry-login-server cemsregistry.azurecr.io \
  --registry-username cemsregistry \
  --registry-password YOUR_ACR_PASSWORD \
  --dns-name-label cems-backend \
  --ports 8080 \
  --environment-variables \
    SPRING_DATASOURCE_URL=jdbc:postgresql://cems-postgres.postgres.database.azure.com:5432/cems_db \
    SPRING_DATASOURCE_USERNAME=cems_user@cems-postgres \
    SPRING_DATASOURCE_PASSWORD=YOUR_DB_PASSWORD
```

#### 6. Set Up Application Gateway (Optional)

1. Create Application Gateway via Azure Portal
2. Configure backend pool pointing to container instances
3. Set up SSL certificate
4. Configure routing rules

---

## Option 3: Google Cloud Platform (GCP)

### Architecture Overview
```
Internet
   ↓
Cloud Load Balancing
   ↓
Cloud Run / GKE
   ↓
Cloud SQL (PostgreSQL)
```

### Step-by-Step GCP Deployment

#### 1. Prerequisites
- GCP Account
- gcloud CLI installed
- Docker installed

#### 2. Create Project and Enable APIs

```bash
gcloud config set project YOUR_PROJECT_ID

# Enable required APIs
gcloud services enable \
  cloudbuild.googleapis.com \
  run.googleapis.com \
  sql-component.googleapis.com \
  sqladmin.googleapis.com
```

#### 3. Create Cloud SQL PostgreSQL Instance

```bash
gcloud sql instances create cems-db \
  --database-version=POSTGRES_14 \
  --tier=db-f1-micro \
  --region=us-central1 \
  --root-password=YOUR_SECURE_PASSWORD

# Create database
gcloud sql databases create cems_db --instance=cems-db

# Create user
gcloud sql users create cems_user \
  --instance=cems-db \
  --password=YOUR_USER_PASSWORD
```

#### 4. Build and Push to Container Registry

```bash
# Configure Docker for GCR
gcloud auth configure-docker

# Build and push
docker build -t gcr.io/YOUR_PROJECT_ID/cems-backend backend-java/
docker push gcr.io/YOUR_PROJECT_ID/cems-backend:latest
```

#### 5. Deploy to Cloud Run

```bash
gcloud run deploy cems-backend \
  --image gcr.io/YOUR_PROJECT_ID/cems-backend:latest \
  --platform managed \
  --region us-central1 \
  --allow-unauthenticated \
  --set-env-vars SPRING_DATASOURCE_URL=jdbc:postgresql:///cems_db,SPRING_DATASOURCE_USERNAME=cems_user \
  --add-cloudsql-instances YOUR_PROJECT_ID:us-central1:cems-db
```

#### 6. Set Up Cloud Load Balancing

1. Create Cloud Load Balancer
2. Configure backend services
3. Set up SSL certificates
4. Configure forwarding rules

---

## Option 4: DigitalOcean (Simplified)

### Architecture Overview
```
Internet
   ↓
Load Balancer
   ↓
Droplets (Docker Compose)
   ↓
Managed PostgreSQL Database
```

### Step-by-Step DigitalOcean Deployment

#### 1. Prerequisites
- DigitalOcean Account
- doctl CLI installed (optional)

#### 2. Create Managed PostgreSQL Database

1. Go to Databases → Create Database
2. Choose PostgreSQL 14
3. Plan: Basic ($15/month minimum)
4. Region: Choose closest
5. Create database cluster
6. Note connection details

#### 3. Create Droplet

1. Go to Droplets → Create Droplet
2. Choose: Docker on Ubuntu
3. Size: 4 GB RAM minimum (8 GB recommended)
4. Region: Same as database
5. Add SSH keys
6. Create droplet

#### 4. Deploy Application

```bash
# SSH into droplet
ssh root@YOUR_DROPLET_IP

# Clone repository
git clone YOUR_REPO_URL
cd CEMS

# Update docker-compose.yml with database connection
# Edit docker-compose.yml:
# - Update DATASOURCE_URL to use DigitalOcean database
# - Update DATASOURCE_PASSWORD

# Start services
docker-compose up -d

# Check status
docker-compose ps
```

#### 5. Configure Nginx (if needed)

```bash
# Install Nginx
apt update
apt install nginx

# Copy nginx config
cp nginx.conf /etc/nginx/sites-available/cems
ln -s /etc/nginx/sites-available/cems /etc/nginx/sites-enabled/
nginx -t
systemctl reload nginx
```

#### 6. Set Up SSL with Let's Encrypt

```bash
apt install certbot python3-certbot-nginx
certbot --nginx -d yourdomain.com
```

#### 7. Create Load Balancer (Optional for High Availability)

1. Go to Networking → Load Balancers
2. Create Load Balancer
3. Forwarding Rules: HTTP (80) → HTTP (80), HTTPS (443) → HTTPS (443)
4. Health Checks: Configure for backend
5. Add Droplets to backend pool

---

## Cost Comparison (Approximate Monthly)

| Platform | Basic Setup | Production Setup |
|----------|------------|------------------|
| AWS | $50-100 | $200-500 |
| Azure | $60-120 | $250-600 |
| GCP | $50-100 | $200-500 |
| DigitalOcean | $25-50 | $100-300 |

*Costs vary based on usage, region, and instance sizes*

---

## Recommended Choice

**For beginners:** DigitalOcean (simplest, good documentation)
**For enterprises:** AWS (most comprehensive, best for scale)
**For Microsoft ecosystem:** Azure (integrated with Office 365, Active Directory)
**For modern workloads:** GCP (good for containers, serverless)

---

## Quick Start Commands

### AWS Quick Start
```bash
# See aws-deploy.sh script
```

### Azure Quick Start
```bash
# See azure-deploy.sh script
```

### GCP Quick Start
```bash
# See gcp-deploy.sh script
```

### DigitalOcean Quick Start
```bash
# See digitalocean-deploy.sh script
```

---

## Post-Deployment Checklist

- [ ] Database is accessible and secure
- [ ] All services are running
- [ ] SSL/TLS certificates configured
- [ ] Domain name configured
- [ ] Environment variables set
- [ ] Backups configured
- [ ] Monitoring set up
- [ ] Logging configured
- [ ] Security groups/firewalls configured
- [ ] Load balancer health checks passing

---

## Troubleshooting

### Database Connection Issues
- Check security groups/firewall rules
- Verify connection string
- Check credentials
- Test connection from application

### Container Startup Issues
- Check container logs
- Verify environment variables
- Check resource limits
- Verify image is pushed correctly

### Network Issues
- Check load balancer configuration
- Verify security groups
- Check DNS configuration
- Test endpoints directly

---

## Support

For detailed platform-specific guides, see:
- AWS: https://docs.aws.amazon.com/
- Azure: https://docs.microsoft.com/azure/
- GCP: https://cloud.google.com/docs
- DigitalOcean: https://docs.digitalocean.com/
