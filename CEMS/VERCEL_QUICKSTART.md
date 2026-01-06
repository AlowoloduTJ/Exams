# ⚡ Quick Start: Deploy to Vercel

## 🚀 5-Minute Deployment

### Step 1: Push Latest Changes
```bash
cd C:\EXAMS\CEMS
git add .
git commit -m "Add Vercel configuration"
git push
```

### Step 2: Import to Vercel

1. **Go to:** https://vercel.com
2. **Click:** "Sign Up" or "Log In" → "Continue with GitHub"
3. **Click:** "Add New..." → "Project"
4. **Find:** `AlowoloduTJ/Exams` → Click "Import"

### Step 3: Configure

- **Framework Preset:** `Other`
- **Root Directory:** `frontend` (or leave empty)
- **Build Command:** (leave empty)
- **Output Directory:** (leave empty)
- **Install Command:** (leave empty)

### Step 4: Deploy

- Click **"Deploy"**
- Wait 1-2 minutes
- Get your live URL! 🎉

---

## ⚠️ IMPORTANT: Update API URL

**Before the frontend works:**

1. **Deploy backend** to Railway/Render (separate step)
2. **Edit** `frontend/js/config.js`
3. **Change** line 8:
   ```javascript
   const PRODUCTION_API_URL = 'https://your-backend-url.railway.app/api';
   ```
4. **Push changes:**
   ```bash
   git add frontend/js/config.js
   git commit -m "Update API URL"
   git push
   ```
5. **Vercel auto-deploys** your changes

---

## 📍 Find Your URL

**After deployment:**
- URL shown on deployment page
- Or go to: https://vercel.com/dashboard
- Click your project → See URL under "Domains"

---

## 🔄 Automatic Deployments

- ✅ Every GitHub push = Auto deploy
- ✅ Preview URLs for pull requests
- ✅ Production URL updates automatically

---

**Need detailed guide?** See `DEPLOY_TO_VERCEL.md`
