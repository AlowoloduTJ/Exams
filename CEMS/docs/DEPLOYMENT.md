# CEMS Deployment Guide

## Production Deployment Checklist

### Pre-Deployment

- [ ] Review and update all configuration files
- [ ] Generate secure JWT secret (minimum 256 bits)
- [ ] Generate secure encryption key (32 bytes)
- [ ] Configure production database
- [ ] Set up email service (SMTP)
- [ ] Configure domain names
- [ ] Set up SSL/TLS certificates
- [ ] Review security settings
- [ ] Set up monitoring and logging
- [ ] Plan backup strategy

### Environment Variables

Create production `.env` file:

```bash
# Database
DB_HOST=your-db-host
DB_PORT=5432
DB_NAME=cems_db
DB_USER=cems_user
DB_PASSWORD=secure_password_here

# JWT
JWT_SECRET=your_256_bit_secret_key_here

# Encryption
ENCRYPTION_KEY=your_32_byte_encryption_key_here

# Email
SMTP_HOST=smtp.yourdomain.com
SMTP_PORT=587
SMTP_USERNAME=noreply@yourdomain.com
SMTP_PASSWORD=your_smtp_password

# CORS
CORS_ORIGINS=https://yourdomain.com

# Python Services
PYTHON_FACE_URL=http://face-service:5000
PYTHON_AUDIO_URL=http://audio-service:5001
PYTHON_PROCTORING_URL=http://proctoring-service:5002
```

## Deployment Methods

### Method 1: Docker Compose (Recommended)

```bash
# 1. Clone repository
git clone <repository-url>
cd CEMS

# 2. Configure environment
cp .env.example .env
# Edit .env with production values

# 3. Build and deploy
docker-compose -f docker-compose.yml up -d

# 4. Check status
docker-compose ps
docker-compose logs -f
```

### Method 2: Manual Deployment

#### Backend Deployment

```bash
# 1. Build application
cd backend-java
mvn clean package -Pprod

# 2. Run application
java -jar target/cems-1.0.0.jar --spring.profiles.active=prod
```

#### Frontend Deployment

```bash
# 1. Build (if using build tools)
cd frontend
npm run build  # if applicable

# 2. Serve with Nginx
sudo cp nginx.conf /etc/nginx/sites-available/cems
sudo ln -s /etc/nginx/sites-available/cems /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl reload nginx
```

#### Python Services Deployment

```bash
# Option 1: Systemd services
sudo systemctl start cems-face-service
sudo systemctl start cems-audio-service
sudo systemctl start cems-proctoring-service

# Option 2: Docker containers
docker run -d -p 5000:5000 cems-face-service
docker run -d -p 5001:5001 cems-audio-service
docker run -d -p 5002:5002 cems-proctoring-service
```

### Method 3: Cloud Deployment

#### AWS Deployment

1. **EC2 Setup**
   - Launch EC2 instance
   - Install Docker
   - Configure security groups
   - Set up RDS (PostgreSQL)

2. **Deploy**
   ```bash
   ssh into EC2
   git clone repository
   docker-compose up -d
   ```

#### Azure Deployment

1. **App Service Setup**
   - Create App Service
   - Configure database
   - Set environment variables
   - Deploy via Git

#### Google Cloud Deployment

1. **Compute Engine Setup**
   - Create VM instance
   - Install Docker
   - Configure firewall
   - Deploy containers

## Post-Deployment

### Verification

1. **Check Services**
   ```bash
   curl http://localhost:8080/api/health
   curl http://localhost:5000/health
   curl http://localhost:5001/health
   curl http://localhost:5002/health
   ```

2. **Test Login**
   - Access login page
   - Test admin login
   - Test student login

3. **Test Features**
   - Create exam
   - Upload questions
   - Start exam session
   - Submit exam

### Monitoring

1. **Application Logs**
   - Check `/var/cems/logs/cems.log`
   - Monitor error logs
   - Set up log rotation

2. **Database Monitoring**
   - Monitor connection pool
   - Check query performance
   - Monitor disk space

3. **System Resources**
   - CPU usage
   - Memory usage
   - Disk space
   - Network traffic

### Backup Strategy

1. **Database Backup**
   ```bash
   # Daily backup script
   pg_dump -U cems_user cems_db > backup_$(date +%Y%m%d).sql
   ```

2. **File Backup**
   - Backup uploaded files
   - Backup configuration files
   - Store offsite

3. **Automated Backups**
   - Set up cron jobs
   - Use backup tools
   - Test restore procedures

## Security Hardening

1. **SSL/TLS**
   - Install SSL certificates
   - Configure HTTPS redirect
   - Enable HSTS

2. **Firewall**
   - Configure firewall rules
   - Limit access to necessary ports
   - Use security groups (cloud)

3. **Updates**
   - Keep system updated
   - Update dependencies
   - Security patches

4. **Access Control**
   - Strong passwords
   - Change default credentials
   - Use SSH keys

## Scaling

### Horizontal Scaling

1. **Load Balancer**
   - Set up load balancer
   - Configure multiple instances
   - Session management

2. **Database Replication**
   - Master-slave replication
   - Read replicas
   - Connection pooling

### Vertical Scaling

1. **Resource Upgrade**
   - Increase CPU/RAM
   - Upgrade database
   - Optimize queries

## Troubleshooting

### Common Issues

1. **Database Connection**
   - Check credentials
   - Verify network access
   - Check firewall rules

2. **Service Not Starting**
   - Check logs
   - Verify ports available
   - Check dependencies

3. **Performance Issues**
   - Check resource usage
   - Review query performance
   - Optimize configurations

## Rollback Procedure

1. **Stop Services**
   ```bash
   docker-compose down
   ```

2. **Restore Backup**
   ```bash
   psql -U cems_user -d cems_db < backup.sql
   ```

3. **Revert Code**
   ```bash
   git checkout previous-version
   docker-compose up -d
   ```

## Maintenance

### Regular Tasks

- Daily: Check logs and errors
- Weekly: Review performance metrics
- Monthly: Security updates
- Quarterly: Full system backup test

### Updates

1. **Code Updates**
   ```bash
   git pull
   docker-compose build
   docker-compose up -d
   ```

2. **Database Migrations**
   - Review migration scripts
   - Test on staging
   - Apply to production

## Support

For deployment issues, refer to:
- INSTALLATION.md for setup
- API.md for API documentation
- System logs for errors
