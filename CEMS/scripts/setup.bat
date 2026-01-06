@echo off
REM CEMS Setup Script for Windows

echo === CEMS Installation Script ===

REM Check Java
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed. Please install Java 11+
    exit /b 1
)
echo Java found

REM Check Maven
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Maven is not installed. Please install Maven 3.6+
    exit /b 1
)
echo Maven found

REM Check PostgreSQL
psql --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: PostgreSQL is not installed. Please install PostgreSQL 12+
    exit /b 1
)
echo PostgreSQL found

REM Check Python
python --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Python 3 is not installed. Please install Python 3.8+
    exit /b 1
)
echo Python found

echo.
echo Please run the following commands manually:
echo 1. Create database: psql -U postgres -c "CREATE DATABASE cems_db; CREATE USER cems_user WITH PASSWORD 'cems_password'; GRANT ALL PRIVILEGES ON DATABASE cems_db TO cems_user;"
echo 2. Run schema: psql -U cems_user -d cems_db -f database\schema.sql
echo 3. Run seed data: psql -U cems_user -d cems_db -f database\seed_data.sql
echo 4. Install Python dependencies: pip install -r python-services\requirements.txt
echo 5. Build backend: cd backend-java ^&^& mvn clean install
echo.
pause
