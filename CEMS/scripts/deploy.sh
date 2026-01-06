#!/bin/bash

# CEMS Deployment Script

set -e

echo "=== CEMS Deployment Script ==="

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "ERROR: Docker is not installed"
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null; then
    echo "ERROR: Docker Compose is not installed"
    exit 1
fi

# Load environment variables
if [ -f .env ]; then
    export $(cat .env | xargs)
else
    echo "WARNING: .env file not found. Using defaults."
fi

# Stop existing containers
echo "Stopping existing containers..."
docker-compose down

# Pull latest images (if using pre-built images)
# docker-compose pull

# Build images
echo "Building images..."
docker-compose build

# Start services
echo "Starting services..."
docker-compose up -d

# Wait for services to be ready
echo "Waiting for services to start..."
sleep 10

# Check service health
echo "Checking service health..."
docker-compose ps

# Run database migrations (if needed)
# echo "Running database migrations..."
# docker-compose exec backend mvn flyway:migrate

echo ""
echo "=== Deployment Complete ==="
echo "Services are starting up. Check logs with: docker-compose logs -f"
echo "Access the application at: http://localhost:3000"
