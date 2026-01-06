// Proctoring JavaScript

let focusLossStartTime = null;
let noiseStartTime = null;
let audioContext = null;
let microphone = null;

const FOCUS_THRESHOLD = 2000; // 2 seconds
const NOISE_WARNING_THRESHOLD = 4000; // 4 seconds
const NOISE_LOGOUT_THRESHOLD = 15000; // 15 seconds

document.addEventListener('DOMContentLoaded', function() {
    if (window.location.pathname.includes('exam-interface.html')) {
        startProctoring();
    }
});

function startProctoring() {
    startFocusTracking();
    startAudioMonitoring();
}

function startFocusTracking() {
    let lastFocusTime = Date.now();
    
    document.addEventListener('visibilitychange', function() {
        if (document.hidden) {
            focusLossStartTime = Date.now();
        } else {
            focusLossStartTime = null;
            lastFocusTime = Date.now();
        }
    });
    
    window.addEventListener('blur', function() {
        focusLossStartTime = Date.now();
    });
    
    window.addEventListener('focus', function() {
        focusLossStartTime = null;
        lastFocusTime = Date.now();
    });
    
    setInterval(() => {
        if (focusLossStartTime) {
            const focusDuration = Date.now() - focusLossStartTime;
            if (focusDuration > FOCUS_THRESHOLD) {
                showWarning('FOCUS ON YOUR EXAMINATION');
            }
        }
    }, 1000);
}

async function startAudioMonitoring() {
    try {
        audioContext = new (window.AudioContext || window.webkitAudioContext)();
        const stream = await navigator.mediaDevices.getUserMedia({ audio: true });
        microphone = audioContext.createMediaStreamSource(stream);
        
        const analyser = audioContext.createAnalyser();
        microphone.connect(analyser);
        
        const dataArray = new Uint8Array(analyser.frequencyBinCount);
        
        setInterval(() => {
            analyser.getByteFrequencyData(dataArray);
            const average = dataArray.reduce((a, b) => a + b) / dataArray.length;
            
            if (average > 30) { // Noise threshold
                if (!noiseStartTime) {
                    noiseStartTime = Date.now();
                } else {
                    const noiseDuration = Date.now() - noiseStartTime;
                    if (noiseDuration > NOISE_LOGOUT_THRESHOLD) {
                        logoutUser();
                    } else if (noiseDuration > NOISE_WARNING_THRESHOLD) {
                        showWarning('YOU WILL BE LOGGED OUT OF THIS EXAMINATION IF THIS NOISE IS NOT STOPPED NOW!');
                    }
                }
            } else {
                noiseStartTime = null;
            }
        }, 1000);
    } catch (error) {
        console.error('Error starting audio monitoring:', error);
    }
}

function showWarning(message) {
    const warningDiv = document.createElement('div');
    warningDiv.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        background: #e74c3c;
        color: white;
        padding: 1rem;
        text-align: center;
        font-weight: bold;
        z-index: 10000;
    `;
    warningDiv.textContent = message;
    document.body.appendChild(warningDiv);
    
    setTimeout(() => {
        warningDiv.remove();
    }, 5000);
}

function logoutUser() {
    alert('You have been logged out due to excessive noise.');
    removeToken();
    window.location.href = '../login.html';
}

function removeToken() {
    localStorage.removeItem('token');
}
