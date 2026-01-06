# 🚀 Deploy CEMS to Vercel - Guide

## ⚠️ Important Limitations

**Vercel is NOT suitable for deploying the full CEMS stack because:**
- ❌ Java Spring Boot backend (requires Java runtime)
- ❌ PostgreSQL database (requires persistent database)
- ❌ Python microservices (Flask apps need different hosting)

**However, you CAN deploy:**
- ✅ Static frontend files to Vercel
- ⚠️ Backend must be hosted elsewhere (Railway, Render, Heroku, AWS, etc.)

## 📋 Option 1: Deploy Frontend Only to Vercel

If you deploy only the frontend, you'll need to:
1. Host backend separately (Railway, Render, etc.)
2. Update frontend API URLs to point to your backend
3. Deploy frontend to Vercel

## 🎯 Step-by-Step: Deploy to Vercel

### Step 1: Import GitHub Repository

1. **Sign in to Vercel**
   - Go to https://vercel.com
   - Click "Sign Up" or "Log In"
   - Choose "Continue with GitHub"
   - Authorize Vercel to access your GitHub account

2. **Import Repository**
   - Click "Add New..." → "Project"
   - Click "Import" next to your repository: `AlowoloduTJ/Exams`
   - Or paste: `https://github.com/AlowoloduTJ/Exams`

### Step 2: Configure Project Settings

**Project Name:** `cems` or `exams`

**Framework Preset:**
- Choose **"Other"** or **"Vite"** (if you have a build process)
- For static frontend: Choose **"Other"**

**Root Directory:**
- Set to: `frontend` (if deploying frontend only)
- Or leave empty for root

**Build Command:** (Optional)
- Leave empty for static files
- Or: `npm run build` if you have a build process

**Output Directory:**
- For static frontend: `frontend` or leave default
- Vercel will auto-detect if it's empty

**Install Command:**
- Leave empty (no dependencies needed for static HTML)

**Environment Variables:**
Add these if needed:
```
REACT_APP_API_URL=https://your-backend-url.com/api
VITE_API_URL=https://your-backend-url.com/api
NEXT_PUBLIC_API_URL=https://your-backend-url.com/api
```

### Step 3: Deploy

1. Click **"Deploy"**
2. Wait 1-2 minutes for deployment
3. Vercel will provide a live URL

### Step 4: Access Your Dashboard

**After deployment:**
- Your project dashboard: https://vercel.com/dashboard
- Project URL: https://your-project-name.vercel.app
- You can also find it in your GitHub repo → Deployments tab

## 🔧 Configuration Files

### Option A: Frontend Only Deployment

Create `vercel.json` in the root:

```json
{
  "version": 2,
  "builds": [
    {
      "src": "frontend/**",
      "use": "@vercel/static"
    }
  ],
  "routes": [
    {
      "src": "/(.*)",
      "dest": "/frontend/$1"
    }
  ],
  "headers": [
    {
      "source": "/api/(.*)",
      "headers": [
        {
          "key": "Access-Control-Allow-Origin",
          "value": "*"
        },
        {
          "key": "Access-Control-Allow-Methods",
          "value": "GET, POST, PUT, DELETE, OPTIONS"
        },
        {
          "key": "Access-Control-Allow-Headers",
          "value": "Content-Type, Authorization"
        }
      ]
    }
  ]
}
```

### Option B: Update Frontend API URLs

If deploying frontend only, update API URLs in:
- `frontend/js/api-service.js`
- `frontend/js/app.js`
- Any config files

Change from:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

To:
```javascript
const API_BASE_URL = 'https://your-backend-url.com/api';
```

## 🚫 Why Full Stack Won't Work on Vercel

| Component | Can Deploy? | Why |
|-----------|-------------|-----|
| Frontend (HTML/CSS/JS) | ✅ Yes | Static files |
| Java Spring Boot | ❌ No | Requires JVM, not supported |
| PostgreSQL | ❌ No | Requires persistent database |
| Python Services | ⚠️ Partial | Could use serverless, but complex |

## 💡 Recommended Alternatives

### For Full Stack Deployment:

1. **Railway** (Recommended - Easy)
   - Deploy all services
   - PostgreSQL included
   - https://railway.app

2. **Render**
   - Free tier available
   - Supports Docker
   - https://render.com

3. **Docker + Cloud Platform**
   - AWS, Azure, GCP, DigitalOcean
   - Use docker-compose
   - See `CLOUD_DEPLOYMENT.md`

4. **Heroku** (Limited free tier)
   - Easy deployment
   - PostgreSQL addon
   - https://heroku.com

## 📝 Next Steps

### If Deploying Frontend Only:
1. ✅ Deploy frontend to Vercel (this guide)
2. ⚠️ Deploy backend to Railway/Render
3. ⚠️ Update frontend API URLs
4. ⚠️ Configure CORS on backend

### If Deploying Full Stack:
1. ❌ Don't use Vercel
2. ✅ Use Railway, Render, or Docker deployment
3. ✅ See `DOCKER_DEPLOYMENT.md` or `CLOUD_DEPLOYMENT.md`

## 🔗 Useful Links

- Vercel Dashboard: https://vercel.com/dashboard
- Vercel Docs: https://vercel.com/docs
- Your Repository: https://github.com/AlowoloduTJ/Exams

---

**Note:** For a complete CEMS deployment, Vercel alone is not sufficient. Consider Railway or Render for full-stack hosting, or use Docker on a cloud platform.
