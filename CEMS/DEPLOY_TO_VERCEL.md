# 🚀 Deploy CEMS to Vercel - Complete Guide

## ⚠️ IMPORTANT: Vercel Limitations

**Vercel can ONLY deploy your frontend (HTML/CSS/JS files).**

**You CANNOT deploy on Vercel:**
- ❌ Java Spring Boot backend (requires Java runtime)
- ❌ PostgreSQL database (requires persistent database)
- ❌ Python microservices (Flask apps)

**You MUST host backend separately:**
- ✅ Use Railway, Render, Heroku, or AWS for backend
- ✅ Update frontend API URLs to point to your backend
- ✅ Configure CORS on backend to allow Vercel domain

---

## 📋 Step-by-Step: Deploy Frontend to Vercel

### Step 1: Sign In to Vercel

1. Go to **https://vercel.com**
2. Click **"Sign Up"** or **"Log In"**
3. Choose **"Continue with GitHub"**
4. Authorize Vercel to access your GitHub account

### Step 2: Import Your Repository

1. Click **"Add New..."** → **"Project"**
2. You'll see a list of your GitHub repositories
3. Find **"AlowoloduTJ/Exams"** and click **"Import"**
   - Or paste repository URL: `https://github.com/AlowoloduTJ/Exams`

### Step 3: Configure Project Settings

**On the "Configure Project" page:**

#### Project Name:
- Keep default: `exams` or change to `cems`

#### Framework Preset:
- Select **"Other"** (your frontend is static HTML/CSS/JS)

#### Root Directory:
- Set to: `frontend`
- Or leave empty and Vercel will use root

#### Build Command:
- **Leave empty** (no build needed for static files)

#### Output Directory:
- Leave default or set to: `.`

#### Install Command:
- **Leave empty** (no npm dependencies)

#### Environment Variables:
Click **"Add"** and add these (replace with your actual backend URL):

```
REACT_APP_API_URL=https://your-backend-url.railway.app/api
VITE_API_URL=https://your-backend-url.railway.app/api
NEXT_PUBLIC_API_URL=https://your-backend-url.railway.app/api
API_BASE_URL=https://your-backend-url.railway.app/api
```

**Note:** You'll add these AFTER deploying your backend to Railway/Render.

### Step 4: Deploy

1. Scroll down and click **"Deploy"**
2. Wait 1-3 minutes for deployment
3. Vercel will build and deploy your frontend

### Step 5: Access Your Live URL

**After deployment completes:**

1. **You'll see:**
   - ✅ "Congratulations! Your project has been deployed"
   - 🌐 A live URL like: `https://exams-abc123.vercel.app`

2. **Click the URL** or **"Visit"** button to see your site

---

## 📍 Finding Your Project Dashboard and URL

### Method 1: After Deployment
- The URL is shown immediately after deployment
- Click **"Visit"** to open it

### Method 2: Vercel Dashboard
1. Go to **https://vercel.com/dashboard**
2. You'll see your project: **"exams"** (or project name you chose)
3. Click on it to see:
   - **Overview:** Latest deployments, URLs
   - **Deployments:** All deployment history
   - **Settings:** Project configuration
   - **Domains:** Custom domains
   - **Analytics:** Traffic data

### Method 3: GitHub Repository
1. Go to **https://github.com/AlowoloduTJ/Exams**
2. Click **"Settings"** → **"Pages"** or check **"Deployments"** tab
3. You'll see Vercel deployments listed there

---

## 🔧 Configure API URLs (REQUIRED)

**Before the frontend works, you must:**

### 1. Deploy Backend First

Deploy your backend to:
- **Railway** (Recommended - Easy): https://railway.app
- **Render**: https://render.com
- **Heroku**: https://heroku.com

### 2. Update Frontend API URLs

After backend is deployed, update these files:

**Option A: Use Environment Variables (Recommended)**

1. Go to Vercel Dashboard → Your Project → **Settings** → **Environment Variables**
2. Add:
   ```
   API_BASE_URL=https://your-backend-url.railway.app/api
   ```
3. Redeploy

**Option B: Update Code Directly**

Edit these files:
- `frontend/js/app.js`
- `frontend/js/api-service.js`
- `frontend/js/auth.js`

Change:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

To:
```javascript
const API_BASE_URL = process.env.API_BASE_URL || 'https://your-backend-url.railway.app/api';
```

Or for static files, hardcode:
```javascript
const API_BASE_URL = 'https://your-backend-url.railway.app/api';
```

### 3. Configure CORS on Backend

Update your Spring Boot backend `SecurityConfig.java`:

```java
@Bean
public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration configuration = new CorsConfiguration();
    configuration.setAllowedOrigins(Arrays.asList(
        "https://your-project.vercel.app",
        "https://your-project.vercel.app"
    ));
    configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
    configuration.setAllowedHeaders(Arrays.asList("*"));
    configuration.setAllowCredentials(true);
    
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/api/**", configuration);
    return source;
}
```

---

## 🔄 Automatic Deployments

**How it works:**
1. ✅ Every push to `main` branch automatically triggers deployment
2. ✅ Vercel builds and deploys automatically
3. ✅ You get instant preview URLs for pull requests
4. ✅ Production URL updates automatically

**To trigger manual deployment:**
1. Go to Vercel Dashboard → Your Project
2. Click **"Deployments"** tab
3. Click **"Redeploy"** on any deployment
4. Or push changes to GitHub

---

## 📱 Sharing Your Live URL

Your Vercel deployment gives you:

1. **Production URL:**
   - Format: `https://exams-abc123.vercel.app`
   - This is your live website
   - Share this with anyone

2. **Custom Domain (Optional):**
   - Go to **Settings** → **Domains**
   - Add your custom domain (e.g., `cems.yourdomain.com`)
   - Follow DNS setup instructions

3. **Preview URLs:**
   - Every deployment gets a unique URL
   - Perfect for testing before production

---

## ✅ Complete Deployment Checklist

- [ ] Sign in to Vercel with GitHub
- [ ] Import repository: `AlowoloduTJ/Exams`
- [ ] Configure project (Framework: Other, Root: frontend)
- [ ] Deploy frontend
- [ ] Get live URL from dashboard
- [ ] Deploy backend to Railway/Render (separate)
- [ ] Update frontend API URLs
- [ ] Configure CORS on backend
- [ ] Test full application
- [ ] Share live URL

---

## 🆘 Troubleshooting

### Deployment Fails

**Check:**
- Root directory is correct (`frontend` or `.`)
- Framework preset is "Other"
- No build errors in logs

### Frontend Can't Connect to Backend

**Check:**
- Backend is deployed and running
- API URL is correct (not localhost)
- CORS is configured on backend
- Environment variables are set in Vercel

### 404 Errors

**Check:**
- `vercel.json` routing is correct
- File paths are correct
- Try accessing `/frontend/index.html` directly

---

## 📚 Next Steps

1. ✅ Deploy frontend to Vercel (this guide)
2. ⚠️ **Deploy backend separately:**
   - See `CLOUD_DEPLOYMENT.md` for Railway/Render
   - Or use Docker on cloud platform
3. ⚠️ Connect frontend to backend
4. ⚠️ Test complete application

---

## 🔗 Useful Links

- **Vercel Dashboard:** https://vercel.com/dashboard
- **Your Repository:** https://github.com/AlowoloduTJ/Exams
- **Vercel Docs:** https://vercel.com/docs
- **Railway (Backend):** https://railway.app
- **Render (Backend):** https://render.com

---

**Remember:** Vercel only hosts your frontend. You MUST deploy the backend separately!
