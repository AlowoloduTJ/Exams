from flask import Flask, request, jsonify
from flask_cors import CORS
import time

app = Flask(__name__)
CORS(app)

# Store proctoring states
proctoring_states = {}

@app.route('/health', methods=['GET'])
def health():
    return jsonify({"status": "ok"}), 200

@app.route('/check_focus', methods=['POST'])
def check_focus():
    try:
        data = request.json
        student_id = data.get('student_id')
        focus_lost_time = data.get('focus_lost_time')  # Timestamp when focus was lost
        
        if not student_id:
            return jsonify({"error": "Student ID is required"}), 400
        
        current_time = time.time()
        focus_duration = current_time - focus_lost_time if focus_lost_time else 0
        
        # Threshold: 2 seconds
        threshold = 2.0
        warning = focus_duration >= threshold
        
        return jsonify({
            "warning": warning,
            "focus_duration": focus_duration,
            "threshold": threshold
        }), 200
        
    except Exception as e:
        return jsonify({"error": str(e)}), 500

@app.route('/check_noise', methods=['POST'])
def check_noise():
    try:
        data = request.json
        student_id = data.get('student_id')
        noise_start_time = data.get('noise_start_time')
        noise_level = data.get('noise_level', 0.0)
        
        if not student_id:
            return jsonify({"error": "Student ID is required"}), 400
        
        current_time = time.time()
        noise_duration = current_time - noise_start_time if noise_start_time else 0
        
        # Thresholds: 4 seconds warning, 15 seconds logout
        warning_threshold = 4.0
        logout_threshold = 15.0
        
        should_warn = noise_duration >= warning_threshold
        should_logout = noise_duration >= logout_threshold
        
        return jsonify({
            "should_warn": should_warn,
            "should_logout": should_logout,
            "noise_duration": noise_duration,
            "noise_level": noise_level,
            "warning_threshold": warning_threshold,
            "logout_threshold": logout_threshold
        }), 200
        
    except Exception as e:
        return jsonify({"error": str(e)}), 500

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5002, debug=True)
