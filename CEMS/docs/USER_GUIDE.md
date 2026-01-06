# CEMS User Guide

## Table of Contents
1. [Introduction](#introduction)
2. [For Administrators](#for-administrators)
3. [For Students](#for-students)
4. [For Examiners](#for-examiners)

## Introduction

Welcome to the Comprehensive Examination Management System (CEMS). This guide will help you navigate and use the system effectively.

## For Administrators

### Getting Started

1. **Login**
   - Navigate to the login page
   - Use your admin credentials
   - Default: username `admin`, password `password123` (change immediately)

2. **Dashboard**
   - View system statistics
   - Monitor active exams
   - Check pending tasks

### Managing Questions

1. **Upload Questions**
   - Go to "Upload Questions"
   - Upload Excel (.xlsx) or Text (.txt) file
   - Format requirements:
     - Excel: Columns for Question, Option A-D, Correct Answer
     - Text: Q:, A:, B:, C:, D:, Correct: format
   - Minimum 300 questions required per subject

2. **View/Edit Questions**
   - Go to "Questions" page
   - Search and filter questions
   - Edit or delete questions

### Creating Exams

1. **Create New Exam**
   - Go to "Exams" → "Create New"
   - Fill in exam details:
     - Exam name
     - Subject
     - Start/End time
     - Duration
     - Number of questions
   - System validates minimum 300 questions

2. **Manage Exams**
   - View all exams
   - Monitor exam status
   - View exam statistics

### Managing Students

1. **Add Students**
   - Go to "Students" → "Add New"
   - Enter student details:
     - Matric number
     - Full name
     - Email
     - Faculty/Department
     - Class attendance
     - Continuous assessment score
     - Upload passport photo

2. **Bulk Upload**
   - Use Excel file format:
     - Matric Number, Full Name, Email, Faculty, Department, Class Attendance, CA Score

### System Setup

1. **Configure Email Addresses**
   - Go to "Setup"
   - Configure email addresses for:
     - Vice Chancellor
     - Registrar
     - Bursar
     - Librarian
     - Faculty Dean
     - Exam Officers
     - Course Lecturers

2. **Configure Faculties/Departments**
   - Add or edit faculties
   - Add or edit departments
   - Link departments to faculties

## For Students

### Taking an Exam

1. **Login**
   - Use your matric number and password
   - Allow camera and microphone access
   - Complete face verification

2. **Exam Interface**
   - Timer shows remaining time
   - Answer questions by clicking options
   - Use calculator if needed (top right)
   - Answers auto-save every 30 seconds

3. **Proctoring Alerts**
   - "FOCUS ON YOUR EXAMINATION" - if you look away for 2+ seconds
   - "YOU WILL BE LOGGED OUT..." - if noise detected for 4+ seconds
   - Automatic logout if noise continues for 15+ seconds

4. **Submit Exam**
   - Click "Submit Exam" when finished
   - Confirm submission
   - View results (if available)

### Uploading Essays

1. **Upload Essay**
   - Go to "Essay Upload"
   - Select scanned answer sheet (PDF/image)
   - Upload file
   - Wait for confirmation

2. **View Results**
   - Go to "Results"
   - View graded essays
   - See examiner feedback

## For Examiners

### Grading Essays

1. **Login**
   - Use your examiner email and password
   - Access examiner dashboard

2. **View Assigned Essays**
   - Go to "Essay Grading"
   - See essays assigned to you
   - System assigns 3 examiners per essay

3. **Grade Essay**
   - Open essay for grading
   - Score each page
   - Enter cumulative score
   - Add comments
   - Submit scores

4. **Variance Handling**
   - If variance > 10%, essay flagged
   - 4th examiner assigned automatically
   - Re-evaluate if needed

## System Features

### Security
- Single device login enforcement
- Face recognition verification
- Audio monitoring
- Focus tracking
- AES-256 encryption

### Automatic Features
- Question randomization
- Examiner assignment (3 random examiners)
- Variance calculation
- Email notifications
- Result distribution
- Auto-save functionality

## Troubleshooting

### Login Issues
- Check credentials
- Ensure single device (logout from other devices)
- Clear browser cache

### Exam Issues
- Check camera/microphone permissions
- Ensure stable internet connection
- Contact admin if technical issues

### Submission Issues
- Check if exam time hasn't expired
- Verify all answers are saved
- Contact admin if submission fails

## Support

For technical support, contact your system administrator or IT department.
