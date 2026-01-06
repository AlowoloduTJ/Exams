# CEMS API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication

All endpoints (except login) require JWT authentication in the header:
```
Authorization: Bearer <token>
```

## Endpoints

### Authentication

#### POST /auth/login
Student login with face verification support.

**Request Body:**
```json
{
  "matricNumber": "ENG/2019/001",
  "password": "password123",
  "deviceId": "device-unique-id",
  "deviceInfo": "Browser: Chrome, OS: Windows"
}
```

**Response:**
```json
{
  "token": "jwt-token",
  "tokenType": "Bearer",
  "userId": 1,
  "matricNumber": "ENG/2019/001",
  "fullName": "John Doe",
  "role": "STUDENT",
  "examId": 123,
  "faceVerificationRequired": true
}
```

### Questions

#### GET /questions
Get all questions (admin only).

**Query Parameters:**
- `subjectId` (optional): Filter by subject
- `page` (optional): Page number
- `size` (optional): Page size

**Response:**
```json
{
  "content": [
    {
      "id": 1,
      "questionText": "What is...?",
      "optionA": "Option A",
      "optionB": "Option B",
      "optionC": "Option C",
      "optionD": "Option D",
      "correctAnswer": "A",
      "subjectId": 1,
      "points": 1,
      "difficulty": "EASY"
    }
  ],
  "totalElements": 300,
  "totalPages": 10
}
```

#### POST /questions/upload
Upload questions via Excel or Text file (admin only).

**Request:**
- Multipart form data
- File: Excel (.xlsx) or Text (.txt)

**Response:**
```json
{
  "success": true,
  "message": "Questions uploaded successfully",
  "count": 50
}
```

### Exams

#### GET /exams
Get all exams.

#### GET /exams/{id}
Get exam details.

#### POST /exams
Create new exam (admin only).

**Request Body:**
```json
{
  "examName": "Midterm Exam",
  "examType": "OBJECTIVE",
  "subjectId": 1,
  "startTime": "2024-03-01T09:00:00",
  "endTime": "2024-03-01T11:00:00",
  "durationMinutes": 120,
  "totalQuestions": 50,
  "randomizeQuestions": true
}
```

### Student Exam

#### GET /exam/{examId}/start
Start an exam session.

**Response:**
```json
{
  "examId": 1,
  "questions": [...],
  "durationMinutes": 120,
  "startTime": "2024-03-01T09:00:00"
}
```

#### POST /exam/{examId}/submit
Submit exam answers.

**Request Body:**
```json
{
  "answers": {
    "1": "A",
    "2": "B",
    "3": "C"
  }
}
```

#### POST /exam/{examId}/autosave
Auto-save exam progress.

**Request Body:**
```json
{
  "answers": {
    "1": "A",
    "2": "B"
  },
  "timeSpent": 3600
}
```

### Essay

#### POST /essay/upload
Upload scanned essay answer sheet.

**Request:**
- Multipart form data
- File: PDF or image file

**Response:**
```json
{
  "essayId": 1,
  "message": "Essay uploaded successfully"
}
```

### Results

#### GET /results/student/{studentId}
Get student results.

#### GET /results/exam/{examId}
Get exam results (admin only).

### Proctoring

#### POST /proctoring/focus-lost
Report focus loss event.

**Request Body:**
```json
{
  "studentId": 1,
  "examId": 1,
  "timestamp": "2024-03-01T09:30:00"
}
```

#### POST /proctoring/noise-detected
Report noise detection.

**Request Body:**
```json
{
  "studentId": 1,
  "examId": 1,
  "noiseLevel": 0.75,
  "duration": 5.0
}
```

#### POST /proctoring/face-verification
Verify student face.

**Request Body:**
```json
{
  "studentId": 1,
  "capturedImage": "base64-encoded-image"
}
```

**Response:**
```json
{
  "verified": true,
  "confidence": 0.85
}
```

## Error Responses

All errors follow this format:

```json
{
  "timestamp": "2024-03-01T09:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Error description"
}
```

### Common Status Codes
- `200`: Success
- `201`: Created
- `400`: Bad Request
- `401`: Unauthorized
- `403`: Forbidden
- `404`: Not Found
- `409`: Conflict (e.g., single device violation)
- `500`: Internal Server Error

## Rate Limiting

- Authentication endpoints: 5 requests per minute
- Other endpoints: 100 requests per minute

## WebSocket Events

### Exam Session Events

#### Client → Server
- `join-exam`: Join exam session
- `answer-update`: Update answer
- `focus-event`: Focus change event
- `audio-event`: Audio level event

#### Server → Client
- `time-update`: Remaining time update
- `warning`: Proctoring warning
- `logout`: Force logout
- `exam-end`: Exam ended
