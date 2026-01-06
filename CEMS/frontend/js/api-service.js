// API Service - Centralized API calls
// API_BASE_URL is loaded from config.js
const API_BASE_URL = window.API_BASE_URL || 'http://localhost:8080/api';

class ApiService {
    constructor(baseURL = API_BASE_URL) {
        this.baseURL = baseURL;
    }
    
    async request(endpoint, options = {}) {
        const url = `${this.baseURL}${endpoint}`;
        const config = {
            headers: {
                'Content-Type': 'application/json',
                ...options.headers
            },
            ...options
        };
        
        // Add authentication token
        const token = this.getToken();
        if (token) {
            config.headers['Authorization'] = `Bearer ${token}`;
        }
        
        try {
            const response = await fetch(url, config);
            const data = await response.json();
            
            if (!response.ok) {
                throw new Error(data.message || `HTTP error! status: ${response.status}`);
            }
            
            return data;
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    }
    
    get(endpoint) {
        return this.request(endpoint, { method: 'GET' });
    }
    
    post(endpoint, data) {
        return this.request(endpoint, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    }
    
    put(endpoint, data) {
        return this.request(endpoint, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    }
    
    delete(endpoint) {
        return this.request(endpoint, { method: 'DELETE' });
    }
    
    upload(endpoint, formData) {
        const token = this.getToken();
        return fetch(`${this.baseURL}${endpoint}`, {
            method: 'POST',
            headers: {
                'Authorization': token ? `Bearer ${token}` : ''
            },
            body: formData
        }).then(res => res.json());
    }
    
    getToken() {
        return localStorage.getItem('token');
    }
    
    setToken(token) {
        localStorage.setItem('token', token);
    }
    
    removeToken() {
        localStorage.removeItem('token');
    }
}

// Create singleton instance
const apiService = new ApiService();

// Export functions for backward compatibility
function apiCall(endpoint, method = 'GET', data = null) {
    switch (method.toUpperCase()) {
        case 'GET':
            return apiService.get(endpoint);
        case 'POST':
            return apiService.post(endpoint, data);
        case 'PUT':
            return apiService.put(endpoint, data);
        case 'DELETE':
            return apiService.delete(endpoint);
        default:
            return apiService.get(endpoint);
    }
}
