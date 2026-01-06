#!/bin/bash

# AWS Deployment Script for CEMS
# Prerequisites: AWS CLI configured, Docker installed, ECR repositories created

set -e

REGION=${AWS_REGION:-us-east-1}
ACCOUNT_ID=$(aws sts get-caller-identity --query Account --output text)
ECR_BASE="${ACCOUNT_ID}.dkr.ecr.${REGION}.amazonaws.com"

echo "=== CEMS AWS Deployment Script ==="
echo "Region: $REGION"
echo "Account ID: $ACCOUNT_ID"
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check prerequisites
echo "Checking prerequisites..."
if ! command -v aws &> /dev/null; then
    echo -e "${RED}ERROR: AWS CLI is not installed${NC}"
    exit 1
fi

if ! command -v docker &> /dev/null; then
    echo -e "${RED}ERROR: Docker is not installed${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Prerequisites met${NC}"
echo ""

# Login to ECR
echo "Logging in to ECR..."
aws ecr get-login-password --region $REGION | docker login --username AWS --password-stdin $ECR_BASE
echo -e "${GREEN}✓ ECR login successful${NC}"
echo ""

# Build and push backend
echo "Building and pushing backend image..."
cd backend-java
docker build -t cems-backend:latest .
docker tag cems-backend:latest $ECR_BASE/cems-backend:latest
docker push $ECR_BASE/cems-backend:latest
echo -e "${GREEN}✓ Backend image pushed${NC}"
cd ..
echo ""

# Build and push Python services
echo "Building and pushing Python services..."

cd python-services/face_recognition
docker build -t cems-python-face:latest .
docker tag cems-python-face:latest $ECR_BASE/cems-python-face:latest
docker push $ECR_BASE/cems-python-face:latest
echo -e "${GREEN}✓ Face recognition service pushed${NC}"
cd ../..

cd python-services/audio_analysis
docker build -t cems-python-audio:latest .
docker tag cems-python-audio:latest $ECR_BASE/cems-python-audio:latest
docker push $ECR_BASE/cems-python-audio:latest
echo -e "${GREEN}✓ Audio analysis service pushed${NC}"
cd ../..

cd python-services/proctoring
docker build -t cems-python-proctoring:latest .
docker tag cems-python-proctoring:latest $ECR_BASE/cems-python-proctoring:latest
docker push $ECR_BASE/cems-python-proctoring:latest
echo -e "${GREEN}✓ Proctoring service pushed${NC}"
cd ../..
echo ""

# Build and push frontend
echo "Building and pushing frontend..."
cd frontend
docker build -t cems-frontend:latest -f ../Dockerfile.frontend .
docker tag cems-frontend:latest $ECR_BASE/cems-frontend:latest
docker push $ECR_BASE/cems-frontend:latest
echo -e "${GREEN}✓ Frontend pushed${NC}"
cd ..
echo ""

echo -e "${GREEN}=== All images built and pushed successfully ===${NC}"
echo ""
echo "Next steps:"
echo "1. Create/update ECS task definitions"
echo "2. Update ECS services with new images"
echo "3. Verify deployment in AWS Console"
echo ""
echo "To update ECS service:"
echo "  aws ecs update-service --cluster cems-cluster --service cems-backend-service --force-new-deployment"
