// Authentication JavaScript
// API_BASE_URL is loaded from config.js
const API_BASE_URL = window.API_BASE_URL || 'http://localhost:8080/api';

document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }
});

async function handleLogin(e) {
    e.preventDefault();
    
    const matricNumber = document.getElementById('matricNumber').value;
    const password = document.getElementById('password').value;
    const deviceId = getDeviceId();
    const deviceInfo = navigator.userAgent;
    
    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                matricNumber,
                password,
                deviceId,
                deviceInfo
            })
        });
        
        const data = await response.json();
        
        if (!response.ok) {
            throw new Error(data.message || 'Login failed');
        }
        
        // Store token
        setToken(data.token);
        
        // Check if face verification is required
        if (data.faceVerificationRequired) {
            showFaceVerification();
        } else {
            redirectToExam();
        }
        
    } catch (error) {
        showError(error.message);
    }
}

function showFaceVerification() {
    document.getElementById('faceVerificationArea').style.display = 'block';
    startCamera();
    
    document.getElementById('captureButton').addEventListener('click', captureAndVerify);
}

function startCamera() {
    const video = document.getElementById('videoElement');
    navigator.mediaDevices.getUserMedia({ video: true })
        .then(stream => {
            video.srcObject = stream;
        })
        .catch(err => {
            console.error('Error accessing camera:', err);
            showError('Camera access denied. Please allow camera access.');
        });
}

async function captureAndVerify() {
    const video = document.getElementById('videoElement');
    const canvas = document.getElementById('canvasElement');
    const ctx = canvas.getContext('2d');
    
    canvas.width = video.videoWidth;
    canvas.height = video.videoHeight;
    ctx.drawImage(video, 0, 0);
    
    const imageData = canvas.toDataURL('image/jpeg');
    
    // Here you would send to backend for face verification
    // For now, just redirect
    redirectToExam();
}

function redirectToExam() {
    window.location.href = '../pages/student/exam-interface.html';
}

function getDeviceId() {
    let deviceId = localStorage.getItem('deviceId');
    if (!deviceId) {
        deviceId = generateDeviceId();
        localStorage.setItem('deviceId', deviceId);
    }
    return deviceId;
}

function generateDeviceId() {
    return 'device-' + Date.now() + '-' + Math.random().toString(36).substr(2, 9);
}

function showError(message) {
    const errorDiv = document.getElementById('errorMessage');
    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
}

// Use functions from app.js
function setToken(token) {
    localStorage.setItem('token', token);
}
