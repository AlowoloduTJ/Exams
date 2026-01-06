// Auto-save JavaScript

let autoSaveInterval = null;

function startAutoSave() {
    if (window.location.pathname.includes('exam-interface.html')) {
        autoSaveInterval = setInterval(saveProgress, 30000); // Save every 30 seconds
    }
}

async function saveProgress() {
    const examId = getExamIdFromUrl();
    if (!examId) return;
    
    const answers = getStoredAnswers();
    const timeSpent = getTimeSpent();
    
    try {
        await apiCall(`/exam/${examId}/autosave`, 'POST', {
            answers,
            timeSpent
        });
        console.log('Progress auto-saved');
    } catch (error) {
        console.error('Error auto-saving:', error);
    }
}

function getExamIdFromUrl() {
    const params = new URLSearchParams(window.location.search);
    return params.get('examId');
}

function getStoredAnswers() {
    const stored = localStorage.getItem('examAnswers');
    return stored ? JSON.parse(stored) : {};
}

function getTimeSpent() {
    // Calculate time spent from timer
    return 0; // Implement based on your timer
}
