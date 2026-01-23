# 🚀 Quick Start: Deploy Your APK

## ⚡ 3 Steps to Get Your APK

### Step 1: Push Your Code
```bash
git add .
git commit -m "Ready for deployment"
git push origin claude/football-prediction-app-I2Hni
```

### Step 2: Create a Release
```bash
git tag -a v1.0.0 -m "First release"
git push origin v1.0.0
```

### Step 3: Download Your APK
1. Go to: https://github.com/YOUR_USERNAME/Football-score-predictor/releases
2. Download **FootballPredictor-debug.apk**
3. Install on your Android device!

---

## 🎯 Already Done for You

✅ **GitHub Actions workflows created**
- `.github/workflows/android-build.yml` - Builds on every push
- `.github/workflows/release.yml` - Creates releases with APK

✅ **Automatic builds**
- Triggered on every push
- Triggered on every tag
- Triggered on pull requests

✅ **APK artifacts**
- Available in Actions tab
- Attached to releases

---

## 📥 How to Get Your APK

### Method 1: From GitHub Actions (Any Commit)

1. Go to **Actions** tab
2. Click on latest workflow run
3. Scroll to **Artifacts** section
4. Download **app-debug**
5. Extract the ZIP → Get APK

### Method 2: From Releases (Official Versions)

1. Create a tag: `git tag v1.0.0 && git push origin v1.0.0`
2. Go to **Releases** tab
3. Download **FootballPredictor-debug.apk**
4. Install directly (no ZIP extraction needed)

---

## 🔍 Check Build Status

Visit: https://github.com/YOUR_USERNAME/Football-score-predictor/actions

- ✅ Green checkmark = Build successful
- ❌ Red X = Build failed (click to see logs)
- 🟡 Yellow dot = Build in progress

---

## 📱 Install APK on Android

1. **Download** APK to your phone
2. **Settings** → Security → Enable "Unknown Sources"
3. **Open** the APK file
4. **Tap** "Install"
5. **Launch** the app!

---

## 🆘 Common Issues

### Issue: "Build Failed" in GitHub Actions

**Check**:
- Go to Actions tab
- Click on the failed run
- Read the error logs

**Common fixes**:
- Syntax errors in Kotlin code
- Missing dependencies
- Gradle configuration issues

### Issue: "No APK in Artifacts"

**Solution**:
- Build might still be running (check status)
- Build may have failed (check logs)
- Wait for the workflow to complete

### Issue: "Can't Install APK on Phone"

**Solution**:
1. Enable "Install from Unknown Sources"
2. Android version must be 7.0+
3. Try re-downloading (file may be corrupted)

---

## 🎉 You're All Set!

The workflows are ready. Just:

1. **Push code** → APK builds automatically
2. **Push tag** → Release created with APK
3. **Download** → Install on Android

**Next**: Push a tag to create your first release!

```bash
git tag v1.0.0 -m "Football Predictor v1.0"
git push origin v1.0.0
```
