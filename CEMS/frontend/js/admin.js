// Admin JavaScript

document.addEventListener('DOMContentLoaded', function() {
    if (window.location.pathname.includes('dashboard.html')) {
        loadDashboardStats();
    }
});

async function loadDashboardStats() {
    try {
        const response = await apiCall('/admin/dashboard/stats', 'GET');
        
        if (document.getElementById('totalQuestions')) {
            document.getElementById('totalQuestions').textContent = response.totalQuestions || 0;
        }
        if (document.getElementById('totalStudents')) {
            document.getElementById('totalStudents').textContent = response.totalStudents || 0;
        }
        if (document.getElementById('totalExams')) {
            document.getElementById('totalExams').textContent = response.totalExams || 0;
        }
        if (document.getElementById('pendingEssays')) {
            document.getElementById('pendingEssays').textContent = response.pendingEssays || 0;
        }
    } catch (error) {
        console.error('Error loading dashboard stats:', error);
    }
}

function logout() {
    removeToken();
    window.location.href = '../../pages/login.html';
}

// Use functions from app.js
function removeToken() {
    localStorage.removeItem('token');
}
