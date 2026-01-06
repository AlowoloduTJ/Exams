from flask import Flask, request, jsonify
from flask_cors import CORS
import face_recognition
import numpy as np
import base64
from io import BytesIO
from PIL import Image

app = Flask(__name__)
CORS(app)

@app.route('/health', methods=['GET'])
def health():
    return jsonify({"status": "ok"}), 200

@app.route('/compare', methods=['POST'])
def compare_faces():
    try:
        data = request.json
        image1_base64 = data.get('image1')  # Student passport photo
        image2_base64 = data.get('image2')  # Camera capture
        
        if not image1_base64 or not image2_base64:
            return jsonify({"error": "Both images are required"}), 400
        
        # Decode base64 images
        image1 = decode_base64_image(image1_base64)
        image2 = decode_base64_image(image2_base64)
        
        # Get face encodings
        encoding1 = get_face_encoding(image1)
        encoding2 = get_face_encoding(image2)
        
        if encoding1 is None or encoding2 is None:
            return jsonify({
                "match": False,
                "confidence": 0.0,
                "message": "Could not detect face in one or both images"
            }), 200
        
        # Calculate face distance
        face_distance = face_recognition.face_distance([encoding1], encoding2)[0]
        confidence = 1 - face_distance
        
        # Threshold for matching (0.6 = 60% similarity)
        threshold = 0.6
        match = confidence >= threshold
        
        return jsonify({
            "match": match,
            "confidence": float(confidence),
            "threshold": threshold,
            "face_distance": float(face_distance)
        }), 200
        
    except Exception as e:
        return jsonify({"error": str(e)}), 500

def decode_base64_image(base64_string):
    """Decode base64 string to PIL Image"""
    if base64_string.startswith('data:image'):
        base64_string = base64_string.split(',')[1]
    
    image_data = base64.b64decode(base64_string)
    image = Image.open(BytesIO(image_data))
    return np.array(image)

def get_face_encoding(image):
    """Get face encoding from image"""
    try:
        face_encodings = face_recognition.face_encodings(image)
        if len(face_encodings) > 0:
            return face_encodings[0]
        return None
    except Exception:
        return None

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
