# CEMS - Comprehensive Examination Management System

A comprehensive examination management system designed for technical drawings, laboratory reports, and handwritten examinations with advanced proctoring capabilities.

## Features

### Core Features
- **300+ Objective Questions** with randomization
- **Essay Evaluation** with 3-examiner distribution
- **Advanced Proctoring**:
  - Face recognition and verification
  - Focus tracking (2-second threshold)
  - Audio monitoring (4-second warning, 15-second logout)
  - Single device sign-in enforcement
- **AES-256 Encryption** for data security
- **Auto-save** functionality
- **Scientific Calculator** embedded in exam interface
- **Comprehensive Result Distribution** via email
- **Variance Detection** for essay scoring (10% threshold)

### Question Management
- Upload questions via Excel (.xlsx) or Text (.txt) files
- Correct answers highlighted in bold
- Set exam duration and timing
- View comprehensive statistics
- 300+ question bank with randomization
- Support for multiple subjects

### Exam System
- Timed examinations with countdown timer
- Auto-save progress
- Responsive exam interface
- Scientific calculator integration
- Real-time proctoring alerts

### Essay Evaluation
- Automatic distribution to 3 random examiners
- Email notifications to examiners
- Word count validation
- Page-by-page scoring
- Cumulative score tracking
- Variance flagging for re-evaluation

### Results Distribution
Automatic emailing to:
- Vice Chancellor
- Registrar
- University Bursar
- University Librarian
- Faculty Dean
- Head of Department
- Faculty Exam Officer
- Department Exam Officer
- Course Lecturer(s)
- Deputy Vice Chancellor Academic

### Security & Reliability
- AES-256 encryption
- Single device sign-in
- Data persistence with auto-save
- Input validation
- Error handling
- Responsive design
- Secure data handling

## Technology Stack

### Backend
- **Java 11** with Spring Boot 2.7.14
- **PostgreSQL** database
- **Spring Security** for authentication
- **JWT** for token-based authentication
- **Spring Data JPA** for data access

### Python Services
- Face recognition service
- Audio analysis service
- Proctoring service

### C++ Modules
- AES-256 encryption
- Question randomizer
- Variance calculator

### Frontend
- HTML5, CSS3, JavaScript
- Responsive design
- Real-time monitoring

## Project Structure

```
CEMS/
├── backend-java/          # Spring Boot backend
├── python-services/       # Python microservices
├── cpp-modules/          # C++ native modules
├── frontend/             # Frontend application
├── database/             # Database schemas and scripts
├── docs/                 # Documentation
└── scripts/              # Deployment scripts
```

## Quick Start

See [INSTALLATION.md](docs/INSTALLATION.md) for detailed installation instructions.

## Documentation

- [Installation Guide](docs/INSTALLATION.md)
- [API Documentation](docs/API.md)
- [User Guide](docs/USER_GUIDE.md)
- [Deployment Guide](docs/DEPLOYMENT.md)

## License

Copyright (c) 2024 CEMS Development Team
