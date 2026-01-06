@echo off
REM CEMS Docker Deployment Script for Windows
echo ========================================
echo   CEMS Docker Deployment
echo ========================================
echo.

REM Check if .env exists
if not exist .env (
    echo Creating .env file from template...
    copy env.example .env
    echo.
    echo Please edit .env file with your settings
    echo Press any key to continue after editing .env...
    pause >nul
)

REM Check Docker
echo Checking Docker...
docker --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Docker is not installed or not running
    echo Please install Docker Desktop from https://docs.docker.com/get-docker/
    pause
    exit /b 1
)

echo Docker is ready!
echo.

REM Build and start services
echo Building and starting services...
echo This may take several minutes on first build...
echo.

docker-compose up -d --build

if errorlevel 1 (
    echo.
    echo ERROR: Deployment failed
    echo Check logs with: docker-compose logs
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Deployment Complete!
echo ========================================
echo.
echo Services are running:
echo   Frontend:     http://localhost:3000
echo   Backend API:  http://localhost:8080/api
echo.
echo Default login:
echo   Admin:  username: admin, password: password123
echo   Student: matric: ENG/2019/001, password: password123
echo.
echo Useful commands:
echo   View logs:    docker-compose logs -f
echo   Stop:         docker-compose stop
echo   Status:       docker-compose ps
echo.
pause
