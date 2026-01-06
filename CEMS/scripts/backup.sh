#!/bin/bash

# CEMS Backup Script

set -e

BACKUP_DIR="./backups"
DATE=$(date +%Y%m%d_%H%M%S)
DB_NAME=${DB_NAME:-cems_db}
DB_USER=${DB_USER:-cems_user}

echo "=== CEMS Backup Script ==="

# Create backup directory
mkdir -p "$BACKUP_DIR"

# Database backup
echo "Backing up database..."
PGPASSWORD=${DB_PASSWORD} pg_dump -U "$DB_USER" -h localhost "$DB_NAME" > "$BACKUP_DIR/db_backup_$DATE.sql"

# Compress database backup
gzip "$BACKUP_DIR/db_backup_$DATE.sql"

# Backup uploaded files
if [ -d "./uploads" ]; then
    echo "Backing up uploaded files..."
    tar -czf "$BACKUP_DIR/uploads_backup_$DATE.tar.gz" ./uploads
fi

# Backup configuration files
echo "Backing up configuration files..."
tar -czf "$BACKUP_DIR/config_backup_$DATE.tar.gz" \
    backend-java/src/main/resources/application*.properties \
    docker-compose.yml \
    nginx.conf \
    .env 2>/dev/null || true

# Remove backups older than 30 days
echo "Cleaning up old backups (older than 30 days)..."
find "$BACKUP_DIR" -type f -mtime +30 -delete

echo ""
echo "=== Backup Complete ==="
echo "Backups saved to: $BACKUP_DIR"
echo "Files created:"
ls -lh "$BACKUP_DIR"/*$DATE*

# Optional: Upload to cloud storage
# echo "Uploading to cloud storage..."
# aws s3 cp "$BACKUP_DIR" s3://your-bucket/backups/ --recursive
