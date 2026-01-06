// Face Verification JavaScript

const FACE_VERIFICATION_URL = 'http://localhost:5000';

let videoStream = null;

async function startFaceVerification() {
    try {
        const stream = await navigator.mediaDevices.getUserMedia({ video: true });
        videoStream = stream;
        const video = document.getElementById('videoElement');
        if (video) {
            video.srcObject = stream;
        }
        return true;
    } catch (error) {
        console.error('Error accessing camera:', error);
        return false;
    }
}

async function captureFaceImage() {
    const video = document.getElementById('videoElement');
    const canvas = document.createElement('canvas');
    const ctx = canvas.getContext('2d');
    
    canvas.width = video.videoWidth;
    canvas.height = video.videoHeight;
    ctx.drawImage(video, 0, 0);
    
    return canvas.toDataURL('image/jpeg');
}

async function verifyFace(passportImageBase64, capturedImageBase64) {
    try {
        const response = await fetch(`${FACE_VERIFICATION_URL}/compare`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                image1: passportImageBase64,
                image2: capturedImageBase64
            })
        });
        
        const result = await response.json();
        return result;
    } catch (error) {
        console.error('Face verification error:', error);
        throw error;
    }
}

function stopFaceVerification() {
    if (videoStream) {
        videoStream.getTracks().forEach(track => track.stop());
        videoStream = null;
    }
}

function showFaceVerificationModal() {
    const modal = document.createElement('div');
    modal.className = 'face-verification-overlay';
    modal.innerHTML = `
        <div class="face-verification-box">
            <h2>Face Verification Required</h2>
            <p>Please look at the camera</p>
            <video id="videoElement" autoplay></video>
            <div>
                <button class="btn btn-primary" onclick="captureAndVerifyFace()">Capture & Verify</button>
                <button class="btn" onclick="closeFaceVerificationModal()">Cancel</button>
            </div>
        </div>
    `;
    document.body.appendChild(modal);
    startFaceVerification();
}

function closeFaceVerificationModal() {
    stopFaceVerification();
    const modal = document.querySelector('.face-verification-overlay');
    if (modal) {
        modal.remove();
    }
}

async function captureAndVerifyFace() {
    const capturedImage = await captureFaceImage();
    const passportImage = getStoredPassportImage(); // Get from student data
    
    try {
        const result = await verifyFace(passportImage, capturedImage);
        
        if (result.match && result.confidence >= 0.6) {
            alert('Face verified successfully!');
            closeFaceVerificationModal();
            return true;
        } else {
            alert('YOU NEED FURTHER IDENTIFICATION');
            return false;
        }
    } catch (error) {
        console.error('Verification failed:', error);
        alert('Verification failed. Please try again.');
        return false;
    }
}

function getStoredPassportImage() {
    // This should retrieve the student's passport image from the API
    // For now, return empty string
    return '';
}
