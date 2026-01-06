#!/bin/bash

# CEMS Docker Deployment Script for Linux/Mac

echo "========================================"
echo "  CEMS Docker Deployment"
echo "========================================"
echo ""

# Check if .env exists
if [ ! -f .env ]; then
    echo "Creating .env file from template..."
    cp env.example .env
    echo ""
    echo "Please edit .env file with your settings"
    read -p "Press Enter to continue after editing .env..."
fi

# Check Docker
echo "Checking Docker..."
if ! command -v docker &> /dev/null; then
    echo "ERROR: Docker is not installed"
    echo "Please install Docker from https://docs.docker.com/get-docker/"
    exit 1
fi

if ! docker info > /dev/null 2>&1; then
    echo "ERROR: Docker daemon is not running"
    echo "Please start Docker Desktop or Docker daemon"
    exit 1
fi

echo "Docker is ready!"
echo ""

# Build and start services
echo "Building and starting services..."
echo "This may take several minutes on first build..."
echo ""

docker-compose up -d --build

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Deployment failed"
    echo "Check logs with: docker-compose logs"
    exit 1
fi

echo ""
echo "========================================"
echo "  Deployment Complete!"
echo "========================================"
echo ""
echo "Services are running:"
echo "  Frontend:     http://localhost:3000"
echo "  Backend API:  http://localhost:8080/api"
echo ""
echo "Default login:"
echo "  Admin:  username: admin, password: password123"
echo "  Student: matric: ENG/2019/001, password: password123"
echo ""
echo "Useful commands:"
echo "  View logs:    docker-compose logs -f"
echo "  Stop:         docker-compose stop"
echo "  Status:       docker-compose ps"
echo ""
