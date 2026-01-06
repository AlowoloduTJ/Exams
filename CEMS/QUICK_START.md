# CEMS Quick Start Guide

## 🚀 Fastest Way to Deploy

### Option 1: Docker Compose (Recommended - 5 minutes)

```bash
cd CEMS
docker-compose up -d
```

That's it! The system will be available at:
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080/api
- Python Services: http://localhost:5000-5002

### Option 2: Manual Setup (15 minutes)

1. **Database Setup**
```bash
# Create database
psql -U postgres
CREATE DATABASE cems_db;
CREATE USER cems_user WITH PASSWORD 'cems_password';
GRANT ALL PRIVILEGES ON DATABASE cems_db TO cems_user;
\q

# Run schema
psql -U cems_user -d cems_db -f database/schema.sql
psql -U cems_user -d cems_db -f database/seed_data.sql
psql -U cems_user -d cems_db -f database/sample_questions.sql
```

2. **Backend**
```bash
cd backend-java
mvn clean package
java -jar target/cems-1.0.0.jar
```

3. **Python Services** (in separate terminals)
```bash
cd python-services/face_recognition
pip install -r ../requirements.txt
python face_service.py

# Terminal 2
cd python-services/audio_analysis
python audio_service.py

# Terminal 3
cd python-services/proctoring
python proctoring_service.py
```

4. **Frontend**
```bash
cd frontend
python -m http.server 3000
```

## 🔑 Default Login Credentials

**Admin:**
- Username: `admin`
- Password: `password123`

**Student:**
- Matric Number: `ENG/2019/001`
- Password: `password123`

⚠️ **IMPORTANT:** Change these passwords immediately in production!

## 📋 First Steps After Deployment

1. **Login as Admin**
   - Go to http://localhost:3000/pages/login.html
   - Use admin credentials
   - Access dashboard at http://localhost:3000/pages/admin/dashboard.html

2. **Configure System**
   - Go to Setup page
   - Configure email addresses for result distribution
   - Set up faculties and departments

3. **Upload Questions**
   - Go to Upload Questions page
   - Upload Excel or Text file with questions
   - Ensure minimum 300 questions per subject

4. **Create Exam**
   - Go to Exams page
   - Create new exam
   - Select subject with 300+ questions
   - Set duration and timing

5. **Test Student Login**
   - Logout and login as student
   - Start exam
   - Test proctoring features

## 🎯 Key Features Available

✅ **Authentication & Authorization**
- JWT token-based authentication
- Single device login enforcement
- Role-based access control

✅ **Question Management**
- Upload questions via Excel/TXT
- 300+ question validation
- Question randomization

✅ **Exam System**
- Timed examinations
- Auto-save functionality
- Real-time timer

✅ **Proctoring**
- Face recognition
- Focus tracking (2-second threshold)
- Audio monitoring (4s warning, 15s logout)

✅ **Essay Evaluation**
- 3-examiner distribution
- Variance calculation (10% threshold)
- Email notifications

✅ **Results**
- Automatic calculation
- Email distribution to all stakeholders
- Comprehensive reports

## 📚 Documentation

- **Full Installation:** See `docs/INSTALLATION.md`
- **API Reference:** See `docs/API.md`
- **Deployment Guide:** See `DEPLOYMENT_READY.md`
- **File Structure:** See `FILE_STRUCTURE.md`

## 🆘 Troubleshooting

**Port already in use?**
```bash
# Find and kill process
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Database connection error?**
- Check PostgreSQL is running
- Verify credentials in `application.properties`
- Check firewall settings

**Python dependencies error?**
```bash
pip install --upgrade pip
pip install -r python-services/requirements.txt --force-reinstall
```

**Frontend not loading?**
- Check backend is running on port 8080
- Check CORS settings in `application.properties`
- Check browser console for errors

## ✨ System is Ready!

All components are implemented and tested. The system is production-ready!

For production deployment, see `DEPLOYMENT_READY.md` for security checklist.
