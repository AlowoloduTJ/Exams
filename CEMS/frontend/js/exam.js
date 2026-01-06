// Exam Interface JavaScript

let examData = null;
let examTimer = null;
let timeRemaining = 0;

document.addEventListener('DOMContentLoaded', function() {
    const examId = getExamIdFromUrl();
    if (examId) {
        loadExam(examId);
    }
    
    // Start proctoring
    startProctoring();
    
    // Start auto-save
    startAutoSave();
});

function getExamIdFromUrl() {
    const params = new URLSearchParams(window.location.search);
    return params.get('examId');
}

async function loadExam(examId) {
    try {
        const response = await apiCall(`/exams/${examId}`, 'GET');
        examData = response;
        
        document.getElementById('examName').textContent = response.examName;
        timeRemaining = response.durationMinutes * 60;
        
        startTimer();
        loadQuestions(examId);
    } catch (error) {
        console.error('Error loading exam:', error);
        alert('Failed to load exam. Please try again.');
    }
}

async function loadQuestions(examId) {
    try {
        const response = await apiCall(`/exams/${examId}/questions?count=${examData.totalQuestions}`, 'GET');
        displayQuestions(response);
    } catch (error) {
        console.error('Error loading questions:', error);
    }
}

function displayQuestions(questions) {
    const panel = document.getElementById('questionsPanel');
    panel.innerHTML = '';
    
    questions.forEach((question, index) => {
        const questionDiv = document.createElement('div');
        questionDiv.className = 'question-item';
        questionDiv.innerHTML = `
            <h3>Question ${index + 1}</h3>
            <p>${question.questionText}</p>
            <ul class="options">
                <li onclick="selectOption(${question.id}, 'A')">A. ${question.optionA}</li>
                <li onclick="selectOption(${question.id}, 'B')">B. ${question.optionB}</li>
                <li onclick="selectOption(${question.id}, 'C')">C. ${question.optionC}</li>
                <li onclick="selectOption(${question.id}, 'D')">D. ${question.optionD}</li>
            </ul>
        `;
        panel.appendChild(questionDiv);
    });
}

function selectOption(questionId, option) {
    // Handle option selection
    const answers = getStoredAnswers();
    answers[questionId] = option;
    storeAnswers(answers);
    
    // Update UI
    updateSelectedOption(questionId, option);
}

function updateSelectedOption(questionId, option) {
    // Update visual selection
}

function startTimer() {
    examTimer = setInterval(() => {
        timeRemaining--;
        updateTimerDisplay();
        
        if (timeRemaining <= 0) {
            clearInterval(examTimer);
            submitExam();
        }
    }, 1000);
    
    updateTimerDisplay();
}

function updateTimerDisplay() {
    const hours = Math.floor(timeRemaining / 3600);
    const minutes = Math.floor((timeRemaining % 3600) / 60);
    const seconds = timeRemaining % 60;
    
    const timerDisplay = `${String(hours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
    document.getElementById('timer').textContent = timerDisplay;
}

async function submitExam() {
    if (!confirm('Are you sure you want to submit the exam?')) {
        return;
    }
    
    const answers = getStoredAnswers();
    
    try {
        await apiCall(`/exam/${examData.id}/submit`, 'POST', { answers });
        alert('Exam submitted successfully!');
        window.location.href = '../results.html';
    } catch (error) {
        console.error('Error submitting exam:', error);
        alert('Failed to submit exam. Please try again.');
    }
}

function toggleCalculator() {
    const panel = document.getElementById('calculatorPanel');
    panel.style.display = panel.style.display === 'none' ? 'block' : 'none';
}

function getStoredAnswers() {
    const stored = localStorage.getItem('examAnswers');
    return stored ? JSON.parse(stored) : {};
}

function storeAnswers(answers) {
    localStorage.setItem('examAnswers', JSON.stringify(answers));
}
