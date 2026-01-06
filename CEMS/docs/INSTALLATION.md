# Installation Guide

## Prerequisites

### Required Software
- **Java 11** or higher
- **Maven 3.6+**
- **PostgreSQL 12+**
- **Python 3.8+**
- **Node.js 16+** (for frontend, optional)
- **Docker** and **Docker Compose** (optional, for containerized deployment)
- **CMake 3.10+** (for C++ modules)
- **C++ Compiler** (GCC 7+ or Clang 8+)

### System Requirements
- **Operating System**: Linux, macOS, or Windows 10+
- **RAM**: Minimum 4GB (8GB recommended)
- **Storage**: Minimum 10GB free space
- **Network**: Internet connection for dependencies

## Installation Steps

### 1. Database Setup

#### PostgreSQL Installation
```bash
# Ubuntu/Debian
sudo apt-get update
sudo apt-get install postgresql postgresql-contrib

# macOS
brew install postgresql

# Windows
# Download and install from https://www.postgresql.org/download/windows/
```

#### Create Database
```bash
# Login to PostgreSQL
sudo -u postgres psql

# Create database and user
CREATE DATABASE cems_db;
CREATE USER cems_user WITH PASSWORD 'cems_password';
GRANT ALL PRIVILEGES ON DATABASE cems_db TO cems_user;
\q
```

#### Run Schema Scripts
```bash
# Navigate to database directory
cd CEMS/database

# Run schema
psql -U cems_user -d cems_db -f schema.sql

# Load sample data
psql -U cems_user -d cems_db -f seed_data.sql
psql -U cems_user -d cems_db -f sample_questions.sql
```

### 2. Java Backend Setup

#### Build Backend
```bash
cd CEMS/backend-java
mvn clean install
```

#### Configure Application
Edit `src/main/resources/application.properties`:
```properties
# Update database credentials
spring.datasource.username=cems_user
spring.datasource.password=cems_password

# Update JWT secret (generate a secure key)
jwt.secret=your-secret-key-minimum-256-bits

# Update encryption key (32 bytes)
encryption.key=your-32-byte-encryption-key

# Update email configuration
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

#### Run Backend
```bash
mvn spring-boot:run
# Or
java -jar target/cems-1.0.0.jar
```

Backend will be available at `http://localhost:8080/api`

### 3. Python Services Setup

#### Install Python Dependencies
```bash
cd CEMS/python-services
pip install -r requirements.txt
```

#### Download Face Recognition Model
```bash
# Download dlib shape predictor
cd face_recognition/models
wget http://dlib.net/files/shape_predictor_68_face_landmarks.dat.bz2
bunzip2 shape_predictor_68_face_landmarks.dat.bz2
```

#### Run Python Services
```bash
# Face Recognition Service (Port 5000)
cd face_recognition
python face_service.py

# Audio Analysis Service (Port 5001)
cd ../audio_analysis
python audio_service.py

# Proctoring Service (Port 5002)
cd ../proctoring
python proctoring_service.py

# Or use the API gateway
cd ../api
python main.py
```

### 4. C++ Modules Setup

#### Build C++ Modules
```bash
cd CEMS/cpp-modules

# Build all modules
mkdir build && cd build
cmake ..
make

# Or build individually
cd encryption
mkdir build && cd build
cmake ..
make

cd ../../randomizer
mkdir build && cd build
cmake ..
make

cd ../../variance_calculator
mkdir build && cd build
cmake ..
make
```

### 5. Frontend Setup

#### Option 1: Static Files (No Build Step)
Simply serve the files using any web server:
```bash
cd CEMS/frontend
python -m http.server 3000
# Or use nginx, Apache, etc.
```

#### Option 2: With Node.js (if using build tools)
```bash
cd CEMS/frontend
npm install
npm run build
npm start
```

### 6. Docker Deployment (Recommended)

#### Build and Run with Docker Compose
```bash
cd CEMS
docker-compose up -d
```

This will start all services:
- Backend: http://localhost:8080
- Frontend: http://localhost:3000
- Python Services: http://localhost:5000-5002
- PostgreSQL: localhost:5432

## Configuration

### Environment Variables
Create a `.env` file or set environment variables:

```bash
# Database
DB_HOST=localhost
DB_PORT=5432
DB_NAME=cems_db
DB_USER=cems_user
DB_PASSWORD=cems_password

# JWT
JWT_SECRET=your-secret-key-minimum-256-bits
JWT_EXPIRATION=86400000

# Encryption
ENCRYPTION_KEY=your-32-byte-encryption-key

# Email
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email@gmail.com
SMTP_PASSWORD=your-app-password

# Python Services
PYTHON_FACE_URL=http://localhost:5000
PYTHON_AUDIO_URL=http://localhost:5001
PYTHON_PROCTORING_URL=http://localhost:5002
```

### Initial Setup via Admin Panel
1. Access admin dashboard: http://localhost:3000/admin
2. Default credentials:
   - Username: `admin`
   - Password: `password123` (CHANGE IMMEDIATELY)
3. Configure:
   - Email addresses for result distribution
   - Faculties and departments
   - System settings

## Verification

### Check Backend
```bash
curl http://localhost:8080/api/health
```

### Check Database
```bash
psql -U cems_user -d cems_db -c "SELECT COUNT(*) FROM questions;"
# Should return 300+
```

### Check Python Services
```bash
curl http://localhost:5000/health
curl http://localhost:5001/health
curl http://localhost:5002/health
```

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```bash
   # Find process using port
   lsof -i :8080
   # Kill process
   kill -9 <PID>
   ```

2. **Database Connection Failed**
   - Check PostgreSQL is running: `sudo systemctl status postgresql`
   - Verify credentials in `application.properties`
   - Check firewall settings

3. **Python Dependencies Issues**
   ```bash
   pip install --upgrade pip
   pip install -r requirements.txt --force-reinstall
   ```

4. **C++ Build Errors**
   - Ensure CMake and C++ compiler are installed
   - Check compiler version: `g++ --version` or `clang++ --version`

## Next Steps

- Review [USER_GUIDE.md](USER_GUIDE.md) for usage instructions
- Check [API.md](API.md) for API documentation
- See [DEPLOYMENT.md](DEPLOYMENT.md) for production deployment

## Support

For issues and questions, please contact the development team or create an issue in the repository.
