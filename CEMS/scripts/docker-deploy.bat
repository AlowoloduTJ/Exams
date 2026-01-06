@echo off
REM CEMS Docker Deployment Script for Windows
REM This script automates the Docker deployment process

echo === CEMS Docker Deployment Script ===
echo.

REM Check prerequisites
echo Checking prerequisites...

where docker >nul 2>&1
if errorlevel 1 (
    echo ERROR: Docker is not installed
    echo Please install Docker Desktop from: https://docs.docker.com/desktop/windows/
    exit /b 1
)

where docker-compose >nul 2>&1
if errorlevel 1 (
    echo ERROR: Docker Compose is not installed
    exit /b 1
)

docker --version
docker-compose --version
echo.

REM Check if .env file exists
if not exist .env (
    echo WARNING: .env file not found
    echo Creating .env from .env.example...
    
    if exist .env.example (
        copy .env.example .env
        echo Please edit .env file with your configuration
        echo Press any key to continue after editing .env...
        pause >nul
    ) else (
        echo ERROR: .env.example not found
        exit /b 1
    )
) else (
    echo .env file found
)
echo.

REM Check Docker daemon
echo Checking Docker daemon...
docker info >nul 2>&1
if errorlevel 1 (
    echo ERROR: Docker daemon is not running
    echo Please start Docker Desktop
    exit /b 1
)
echo Docker daemon is running
echo.

REM Stop existing containers
echo Stopping existing containers (if any)...
docker-compose down 2>nul
echo Cleaned up existing containers
echo.

REM Build images
echo Building Docker images...
echo This may take several minutes on first build...
docker-compose build
if errorlevel 1 (
    echo ERROR: Failed to build images
    exit /b 1
)
echo Images built successfully
echo.

REM Start services
echo Starting services...
docker-compose up -d
if errorlevel 1 (
    echo ERROR: Failed to start services
    exit /b 1
)
echo Services started
echo.

REM Wait for services
echo Waiting for services to initialize...
timeout /t 15 /nobreak >nul
echo.

REM Check service status
echo Service status:
docker-compose ps
echo.

echo === Deployment Complete ===
echo.
echo Services are running:
echo   Frontend:     http://localhost:3000
echo   Backend API:  http://localhost:8080/api
echo   Face Service: http://localhost:5000
echo   Audio Service: http://localhost:5001
echo   Proctoring:   http://localhost:5002
echo.
echo Default credentials:
echo   Admin:  username: admin, password: password123
echo   Student: matric: ENG/2019/001, password: password123
echo.
echo Useful commands:
echo   View logs:       docker-compose logs -f
echo   Stop services:   docker-compose stop
echo   Restart:         docker-compose restart
echo   View status:     docker-compose ps
echo.

pause
