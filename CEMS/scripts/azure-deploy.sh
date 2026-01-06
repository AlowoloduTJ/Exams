#!/bin/bash

# Azure Deployment Script for CEMS
# Prerequisites: Azure CLI installed and logged in

set -e

RESOURCE_GROUP=${RESOURCE_GROUP:-cems-rg}
LOCATION=${LOCATION:-eastus}
ACR_NAME=${ACR_NAME:-cemsregistry}

echo "=== CEMS Azure Deployment Script ==="
echo "Resource Group: $RESOURCE_GROUP"
echo "Location: $LOCATION"
echo ""

# Check prerequisites
echo "Checking prerequisites..."
if ! command -v az &> /dev/null; then
    echo "ERROR: Azure CLI is not installed"
    exit 1
fi

if ! command -v docker &> /dev/null; then
    echo "ERROR: Docker is not installed"
    exit 1
fi

echo "✓ Prerequisites met"
echo ""

# Create resource group if it doesn't exist
echo "Creating resource group..."
az group create --name $RESOURCE_GROUP --location $LOCATION --output none
echo "✓ Resource group ready"
echo ""

# Create ACR if it doesn't exist
echo "Creating Azure Container Registry..."
az acr create --resource-group $RESOURCE_GROUP --name $ACR_NAME --sku Basic --output none 2>/dev/null || echo "ACR already exists"
echo "✓ ACR ready"
echo ""

# Login to ACR
echo "Logging in to ACR..."
az acr login --name $ACR_NAME
echo "✓ ACR login successful"
echo ""

# Build and push images using ACR build
echo "Building and pushing images..."

echo "Building backend..."
az acr build --registry $ACR_NAME --image cems-backend:latest backend-java/ --output none
echo "✓ Backend built and pushed"

echo "Building Python face recognition service..."
az acr build --registry $ACR_NAME --image cems-python-face:latest python-services/face_recognition/ --output none
echo "✓ Face recognition service built and pushed"

echo "Building Python audio service..."
az acr build --registry $ACR_NAME --image cems-python-audio:latest python-services/audio_analysis/ --output none
echo "✓ Audio service built and pushed"

echo "Building Python proctoring service..."
az acr build --registry $ACR_NAME --image cems-python-proctoring:latest python-services/proctoring/ --output none
echo "✓ Proctoring service built and pushed"

echo ""
echo "=== All images built and pushed successfully ==="
echo ""
echo "Next steps:"
echo "1. Create PostgreSQL database: az postgres server create ..."
echo "2. Create container instances or App Service"
echo "3. Configure environment variables"
echo "4. Set up networking and load balancer"
