// API Configuration
// To update the API URL for production:
// 1. Edit this file and change PRODUCTION_API_URL below, OR
// 2. Set window.API_BASE_URL before this script loads

(function() {
    'use strict';
    
    // UPDATE THIS with your production backend URL
    const PRODUCTION_API_URL = 'https://your-backend-url.railway.app/api';
    
    // Determine API URL based on environment
    let apiBaseUrl;
    
    // Check if already set globally (can be set by Vercel or custom script)
    if (typeof window !== 'undefined' && window.API_BASE_URL) {
        apiBaseUrl = window.API_BASE_URL;
    }
    // Check if we're in development (localhost)
    else if (typeof window !== 'undefined' && 
             (window.location.hostname === 'localhost' || 
              window.location.hostname === '127.0.0.1' ||
              window.location.hostname === '')) {
        apiBaseUrl = 'http://localhost:8080/api';
    }
    // Production (Vercel deployment)
    else {
        apiBaseUrl = PRODUCTION_API_URL;
    }
    
    // Make it available globally
    if (typeof window !== 'undefined') {
        window.API_BASE_URL = apiBaseUrl;
        console.log('API Base URL:', apiBaseUrl);
    }
})();
