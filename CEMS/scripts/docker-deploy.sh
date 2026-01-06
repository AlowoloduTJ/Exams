#!/bin/bash

# CEMS Docker Deployment Script
# This script automates the Docker deployment process

set -e

echo "=== CEMS Docker Deployment Script ==="
echo ""

# Colors
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check prerequisites
echo "Checking prerequisites..."

if ! command -v docker &> /dev/null; then
    echo -e "${RED}ERROR: Docker is not installed${NC}"
    echo "Please install Docker from: https://docs.docker.com/get-docker/"
    exit 1
fi

if ! command -v docker-compose &> /dev/null; then
    echo -e "${RED}ERROR: Docker Compose is not installed${NC}"
    echo "Docker Compose usually comes with Docker Desktop"
    exit 1
fi

echo -e "${GREEN}✓ Docker found: $(docker --version)${NC}"
echo -e "${GREEN}✓ Docker Compose found: $(docker-compose --version)${NC}"
echo ""

# Check if .env file exists
if [ ! -f .env ]; then
    echo -e "${YELLOW}WARNING: .env file not found${NC}"
    echo "Creating .env from .env.example..."
    
    if [ -f .env.example ]; then
        cp .env.example .env
        echo -e "${YELLOW}Please edit .env file with your configuration${NC}"
        echo "Press Enter to continue after editing .env, or Ctrl+C to cancel..."
        read
    else
        echo -e "${RED}ERROR: .env.example not found${NC}"
        exit 1
    fi
else
    echo -e "${GREEN}✓ .env file found${NC}"
fi

echo ""

# Check Docker daemon
echo "Checking Docker daemon..."
if ! docker info > /dev/null 2>&1; then
    echo -e "${RED}ERROR: Docker daemon is not running${NC}"
    echo "Please start Docker Desktop or Docker daemon"
    exit 1
fi
echo -e "${GREEN}✓ Docker daemon is running${NC}"
echo ""

# Stop existing containers
echo "Stopping existing containers (if any)..."
docker-compose down 2>/dev/null || true
echo -e "${GREEN}✓ Cleaned up existing containers${NC}"
echo ""

# Build images
echo "Building Docker images..."
echo "This may take several minutes on first build..."
docker-compose build
echo -e "${GREEN}✓ Images built successfully${NC}"
echo ""

# Start services
echo "Starting services..."
docker-compose up -d
echo -e "${GREEN}✓ Services started${NC}"
echo ""

# Wait for services to be ready
echo "Waiting for services to initialize..."
sleep 15

# Check service status
echo ""
echo "Service status:"
docker-compose ps
echo ""

# Wait for database to be ready
echo "Waiting for database to be ready..."
until docker-compose exec -T postgres pg_isready -U cems_user > /dev/null 2>&1; do
    echo "  Waiting for PostgreSQL..."
    sleep 2
done
echo -e "${GREEN}✓ Database is ready${NC}"
echo ""

# Initialize database (if needed)
echo "Checking database initialization..."
DB_INIT_CHECK=$(docker-compose exec -T postgres psql -U cems_user -d cems_db -tAc "SELECT COUNT(*) FROM information_schema.tables WHERE table_schema='public';" 2>/dev/null || echo "0")

if [ "$DB_INIT_CHECK" -eq "0" ] || [ -z "$DB_INIT_CHECK" ]; then
    echo "Initializing database..."
    echo "  Running schema..."
    docker-compose exec -T postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/01-schema.sql > /dev/null 2>&1 || echo "Schema may already exist"
    
    echo "  Loading seed data..."
    docker-compose exec -T postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/02-seed_data.sql > /dev/null 2>&1 || echo "Seed data may already exist"
    
    echo "  Loading sample questions..."
    docker-compose exec -T postgres psql -U cems_user -d cems_db -f /docker-entrypoint-initdb.d/03-sample_questions.sql > /dev/null 2>&1 || echo "Sample questions may already exist"
    
    echo -e "${GREEN}✓ Database initialized${NC}"
else
    echo -e "${GREEN}✓ Database already initialized${NC}"
fi
echo ""

# Health checks
echo "Performing health checks..."
echo ""

# Check backend
echo -n "Backend health check: "
if curl -s http://localhost:8080/api/health > /dev/null 2>&1; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${YELLOW}⚠ Not ready yet (may need more time)${NC}"
fi

# Check Python services
echo -n "Face service health check: "
if curl -s http://localhost:5000/health > /dev/null 2>&1; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${YELLOW}⚠ Not ready yet${NC}"
fi

echo -n "Audio service health check: "
if curl -s http://localhost:5001/health > /dev/null 2>&1; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${YELLOW}⚠ Not ready yet${NC}"
fi

echo -n "Proctoring service health check: "
if curl -s http://localhost:5002/health > /dev/null 2>&1; then
    echo -e "${GREEN}✓ OK${NC}"
else
    echo -e "${YELLOW}⚠ Not ready yet${NC}"
fi

echo ""

# Final information
echo -e "${GREEN}=== Deployment Complete ===${NC}"
echo ""
echo "Services are running:"
echo "  Frontend:     http://localhost:3000"
echo "  Backend API:  http://localhost:8080/api"
echo "  Face Service: http://localhost:5000"
echo "  Audio Service: http://localhost:5001"
echo "  Proctoring:   http://localhost:5002"
echo ""
echo "Default credentials:"
echo "  Admin:  username: admin, password: password123"
echo "  Student: matric: ENG/2019/001, password: password123"
echo -e "${YELLOW}⚠️  IMPORTANT: Change default passwords immediately!${NC}"
echo ""
echo "Useful commands:"
echo "  View logs:       docker-compose logs -f"
echo "  Stop services:   docker-compose stop"
echo "  Restart:         docker-compose restart"
echo "  View status:     docker-compose ps"
echo ""
echo "For detailed logs, run: docker-compose logs -f [service-name]"
