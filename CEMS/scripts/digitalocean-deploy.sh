#!/bin/bash

# DigitalOcean Deployment Script for CEMS
# This script should be run ON the DigitalOcean droplet

set -e

echo "=== CEMS DigitalOcean Deployment Script ==="
echo ""

# Check if running as root
if [ "$EUID" -ne 0 ]; then 
    echo "Please run as root or with sudo"
    exit 1
fi

# Update system
echo "Updating system packages..."
apt update && apt upgrade -y
echo "✓ System updated"
echo ""

# Install Docker if not installed
if ! command -v docker &> /dev/null; then
    echo "Installing Docker..."
    curl -fsSL https://get.docker.com -o get-docker.sh
    sh get-docker.sh
    rm get-docker.sh
    echo "✓ Docker installed"
else
    echo "✓ Docker already installed"
fi
echo ""

# Install Docker Compose if not installed
if ! command -v docker-compose &> /dev/null; then
    echo "Installing Docker Compose..."
    curl -L "https://github.com/docker/compose/releases/latest/download/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose
    chmod +x /usr/local/bin/docker-compose
    echo "✓ Docker Compose installed"
else
    echo "✓ Docker Compose already installed"
fi
echo ""

# Install Git if not installed
if ! command -v git &> /dev/null; then
    echo "Installing Git..."
    apt install git -y
    echo "✓ Git installed"
else
    echo "✓ Git already installed"
fi
echo ""

# Clone or update repository
if [ -d "CEMS" ]; then
    echo "Updating repository..."
    cd CEMS
    git pull
    echo "✓ Repository updated"
else
    echo "Please clone your repository:"
    echo "  git clone YOUR_REPO_URL"
    echo "  cd CEMS"
    exit 1
fi
echo ""

# Create .env file if it doesn't exist
if [ ! -f .env ]; then
    echo "Creating .env file..."
    cat > .env << EOF
# Database Configuration (Update with DigitalOcean database connection)
DB_HOST=your-db-host.db.ondigitalocean.com
DB_PORT=25060
DB_NAME=cems_db
DB_USER=cems_user
DB_PASSWORD=your-secure-password

# SSL Mode (DigitalOcean requires SSL)
DB_SSLMODE=require

# JWT Configuration
JWT_SECRET=your-256-bit-secret-key

# Encryption
ENCRYPTION_KEY=your-32-byte-encryption-key
EOF
    echo "✓ .env file created"
    echo "⚠️  Please update .env file with your database credentials"
    read -p "Press enter to continue after updating .env..."
else
    echo "✓ .env file exists"
fi
echo ""

# Update docker-compose.yml with database connection
echo "Updating docker-compose.yml with database connection..."
# This would need to be done manually or with sed
echo "⚠️  Please update docker-compose.yml DATASOURCE_URL with your database connection"
echo "   Format: jdbc:postgresql://DB_HOST:DB_PORT/DB_NAME?sslmode=require"
read -p "Press enter to continue..."
echo ""

# Start services
echo "Starting CEMS services..."
docker-compose down 2>/dev/null || true
docker-compose up -d
echo "✓ Services started"
echo ""

# Wait for services to be ready
echo "Waiting for services to start..."
sleep 10

# Check service status
echo "Service status:"
docker-compose ps
echo ""

# Install Nginx if not installed
if ! command -v nginx &> /dev/null; then
    echo "Installing Nginx..."
    apt install nginx -y
    echo "✓ Nginx installed"
else
    echo "✓ Nginx already installed"
fi
echo ""

# Configure Nginx
echo "Configuring Nginx..."
cp nginx.conf /etc/nginx/sites-available/cems
ln -sf /etc/nginx/sites-available/cems /etc/nginx/sites-enabled/
rm -f /etc/nginx/sites-enabled/default
nginx -t
systemctl restart nginx
echo "✓ Nginx configured"
echo ""

# Install Certbot for SSL
if ! command -v certbot &> /dev/null; then
    echo "Installing Certbot..."
    apt install certbot python3-certbot-nginx -y
    echo "✓ Certbot installed"
    echo ""
    echo "To set up SSL, run:"
    echo "  certbot --nginx -d yourdomain.com"
else
    echo "✓ Certbot already installed"
fi
echo ""

echo "=== Deployment Complete ==="
echo ""
echo "Services are running. Access at: http://YOUR_DROPLET_IP"
echo ""
echo "To set up SSL:"
echo "  certbot --nginx -d yourdomain.com"
echo ""
echo "To view logs:"
echo "  docker-compose logs -f"
