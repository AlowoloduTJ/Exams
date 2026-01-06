#!/bin/bash

# GCP Deployment Script for CEMS
# Prerequisites: gcloud CLI installed and configured

set -e

PROJECT_ID=${GOOGLE_CLOUD_PROJECT:-your-project-id}
REGION=${REGION:-us-central1}

echo "=== CEMS GCP Deployment Script ==="
echo "Project ID: $PROJECT_ID"
echo "Region: $REGION"
echo ""

# Check prerequisites
echo "Checking prerequisites..."
if ! command -v gcloud &> /dev/null; then
    echo "ERROR: gcloud CLI is not installed"
    exit 1
fi

if ! command -v docker &> /dev/null; then
    echo "ERROR: Docker is not installed"
    exit 1
fi

echo "✓ Prerequisites met"
echo ""

# Set project
echo "Setting GCP project..."
gcloud config set project $PROJECT_ID
echo "✓ Project set"
echo ""

# Enable required APIs
echo "Enabling required APIs..."
gcloud services enable cloudbuild.googleapis.com run.googleapis.com sql-component.googleapis.com sqladmin.googleapis.com --quiet
echo "✓ APIs enabled"
echo ""

# Configure Docker for GCR
echo "Configuring Docker for GCR..."
gcloud auth configure-docker --quiet
echo "✓ Docker configured"
echo ""

# Build and push backend
echo "Building and pushing backend..."
cd backend-java
docker build -t gcr.io/$PROJECT_ID/cems-backend:latest .
docker push gcr.io/$PROJECT_ID/cems-backend:latest
echo "✓ Backend pushed"
cd ..
echo ""

# Build and push Python services
echo "Building and pushing Python services..."

cd python-services/face_recognition
docker build -t gcr.io/$PROJECT_ID/cems-python-face:latest .
docker push gcr.io/$PROJECT_ID/cems-python-face:latest
echo "✓ Face recognition service pushed"
cd ../..

cd python-services/audio_analysis
docker build -t gcr.io/$PROJECT_ID/cems-python-audio:latest .
docker push gcr.io/$PROJECT_ID/cems-python-audio:latest
echo "✓ Audio service pushed"
cd ../..

cd python-services/proctoring
docker build -t gcr.io/$PROJECT_ID/cems-python-proctoring:latest .
docker push gcr.io/$PROJECT_ID/cems-python-proctoring:latest
echo "✓ Proctoring service pushed"
cd ../..
echo ""

echo "=== All images built and pushed successfully ==="
echo ""
echo "Next steps:"
echo "1. Create Cloud SQL instance: gcloud sql instances create ..."
echo "2. Deploy to Cloud Run: gcloud run deploy ..."
echo "3. Configure load balancer"
echo "4. Set up domain and SSL"
