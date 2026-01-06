from flask import Flask, request, jsonify
from flask_cors import CORS
import numpy as np
import audioop
import base64
from io import BytesIO

app = Flask(__name__)
CORS(app)

@app.route('/health', methods=['GET'])
def health():
    return jsonify({"status": "ok"}), 200

@app.route('/detect_noise', methods=['POST'])
def detect_noise():
    try:
        data = request.json
        audio_base64 = data.get('audio')
        duration = data.get('duration', 1.0)  # Duration in seconds
        
        if not audio_base64:
            return jsonify({"error": "Audio data is required"}), 400
        
        # Decode base64 audio
        audio_data = decode_base64_audio(audio_base64)
        
        # Analyze audio
        noise_level = calculate_noise_level(audio_data)
        has_noise = noise_level > 0.1  # Threshold for noise detection
        
        return jsonify({
            "has_noise": has_noise,
            "noise_level": float(noise_level),
            "duration": duration
        }), 200
        
    except Exception as e:
        return jsonify({"error": str(e)}), 500

def decode_base64_audio(base64_string):
    """Decode base64 string to audio data"""
    if base64_string.startswith('data:audio'):
        base64_string = base64_string.split(',')[1]
    
    audio_data = base64.b64decode(base64_string)
    return audio_data

def calculate_noise_level(audio_data):
    """Calculate noise level from audio data"""
    try:
        # Convert to numpy array
        audio_array = np.frombuffer(audio_data, dtype=np.int16)
        
        # Calculate RMS (Root Mean Square) as noise indicator
        rms = np.sqrt(np.mean(audio_array**2))
        
        # Normalize to 0-1 range
        max_rms = 32768.0  # Maximum for 16-bit audio
        normalized_rms = min(rms / max_rms, 1.0)
        
        return normalized_rms
    except Exception:
        return 0.0

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5001, debug=True)
