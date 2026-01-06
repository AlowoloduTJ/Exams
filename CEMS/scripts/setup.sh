#!/bin/bash

# CEMS Setup Script for Linux/macOS

echo "=== CEMS Installation Script ==="

# Check prerequisites
echo "Checking prerequisites..."

# Check Java
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed. Please install Java 11+"
    exit 1
fi
echo "✓ Java found: $(java -version 2>&1 | head -n 1)"

# Check Maven
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed. Please install Maven 3.6+"
    exit 1
fi
echo "✓ Maven found: $(mvn -version | head -n 1)"

# Check PostgreSQL
if ! command -v psql &> /dev/null; then
    echo "ERROR: PostgreSQL is not installed. Please install PostgreSQL 12+"
    exit 1
fi
echo "✓ PostgreSQL found: $(psql --version)"

# Check Python
if ! command -v python3 &> /dev/null; then
    echo "ERROR: Python 3 is not installed. Please install Python 3.8+"
    exit 1
fi
echo "✓ Python found: $(python3 --version)"

# Create database
echo ""
echo "Setting up database..."
read -p "Database name [cems_db]: " DB_NAME
DB_NAME=${DB_NAME:-cems_db}

read -p "Database user [cems_user]: " DB_USER
DB_USER=${DB_USER:-cems_user}

read -sp "Database password: " DB_PASSWORD
echo ""

# Create database and user
sudo -u postgres psql <<EOF
CREATE DATABASE $DB_NAME;
CREATE USER $DB_USER WITH PASSWORD '$DB_PASSWORD';
GRANT ALL PRIVILEGES ON DATABASE $DB_NAME TO $DB_USER;
\q
EOF

# Run schema scripts
echo "Running database schema..."
psql -U $DB_USER -d $DB_NAME -f database/schema.sql
psql -U $DB_USER -d $DB_NAME -f database/seed_data.sql
psql -U $DB_USER -d $DB_NAME -f database/sample_questions.sql

# Update application.properties
echo "Updating configuration..."
sed -i "s/cems_user/$DB_USER/g" backend-java/src/main/resources/application.properties
sed -i "s/cems_password/$DB_PASSWORD/g" backend-java/src/main/resources/application.properties

# Install Python dependencies
echo "Installing Python dependencies..."
cd python-services
pip3 install -r requirements.txt
cd ..

# Build Java backend
echo "Building Java backend..."
cd backend-java
mvn clean install -DskipTests
cd ..

echo ""
echo "=== Setup Complete ==="
echo "Next steps:"
echo "1. Update application.properties with your settings"
echo "2. Run: cd backend-java && mvn spring-boot:run"
echo "3. Start Python services"
echo "4. Serve frontend files"
