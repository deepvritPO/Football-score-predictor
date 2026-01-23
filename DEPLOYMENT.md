# 🚀 Deployment Guide - Football Score Predictor

This guide explains how to build, sign, and deploy your Android APK through GitHub Actions.

## Table of Contents
1. [Quick Start - Automated Builds](#quick-start---automated-builds)
2. [Creating Releases](#creating-releases)
3. [APK Signing (Production)](#apk-signing-production)
4. [Troubleshooting](#troubleshooting)

---

## Quick Start - Automated Builds

### GitHub Actions is Already Set Up! ✅

Every time you push code to GitHub, it automatically:
- ✅ Builds the APK
- ✅ Runs tests
- ✅ Creates downloadable artifacts
- ✅ Generates releases (for tags)

### How to Download Built APKs

#### Method 1: From Actions Tab
1. Go to your GitHub repository
2. Click on **"Actions"** tab
3. Click on the latest workflow run
4. Scroll down to **"Artifacts"** section
5. Download **"app-debug"** (recommended)

#### Method 2: From Releases
1. Go to **"Releases"** section in GitHub
2. Download the latest release APK
3. Install on your Android device

---

## Creating Releases

### Automatic Release on Git Tag

```bash
# Create and push a version tag
git tag -a v1.0.0 -m "Release version 1.0.0"
git push origin v1.0.0
```

This will automatically:
- ✅ Build debug and release APKs
- ✅ Create a GitHub release
- ✅ Upload APKs to the release
- ✅ Generate release notes

### Manual Release via GitHub UI

1. Go to **Actions** tab
2. Select **"Create Release with APK"** workflow
3. Click **"Run workflow"**
4. Enter version number (e.g., `1.0.0`)
5. Click **"Run workflow"** button

---

## APK Signing (Production)

For production releases, you should sign your APK with your own keystore.

### Step 1: Generate Keystore

```bash
keytool -genkey -v -keystore football-predictor.keystore \
  -alias football-predictor \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000

# You'll be asked:
# - Keystore password (remember this!)
# - Your name and organization details
```

**⚠️ IMPORTANT**: Keep your keystore file safe! If you lose it, you cannot update your app.

### Step 2: Encode Keystore for GitHub

```bash
# Convert keystore to base64
base64 football-predictor.keystore > keystore.base64.txt

# Copy the contents of keystore.base64.txt
cat keystore.base64.txt
```

### Step 3: Add GitHub Secrets

1. Go to your GitHub repository
2. Click **Settings** → **Secrets and variables** → **Actions**
3. Click **"New repository secret"** and add:

| Secret Name | Value | Description |
|-------------|-------|-------------|
| `KEYSTORE_FILE` | Contents of `keystore.base64.txt` | Base64-encoded keystore |
| `KEYSTORE_PASSWORD` | Your keystore password | Password you set in Step 1 |
| `KEY_ALIAS` | `football-predictor` | The alias you used |
| `KEY_PASSWORD` | Your key password | Usually same as keystore password |

### Step 4: Update build.gradle.kts

Add signing configuration to `app/build.gradle.kts`:

```kotlin
android {
    // ... existing config

    signingConfigs {
        create("release") {
            // These values come from GitHub secrets
            storeFile = file(System.getenv("KEYSTORE_FILE_PATH") ?: "keystore.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}
```

### Step 5: Update GitHub Workflow

Create `.github/workflows/signed-release.yml`:

```yaml
name: Build Signed APK

on:
  push:
    tags:
      - 'v*.*.*'

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Decode Keystore
        run: |
          echo "${{ secrets.KEYSTORE_FILE }}" | base64 -d > keystore.jks

      - name: Build Signed APK
        run: ./gradlew assembleRelease
        env:
          KEYSTORE_FILE_PATH: keystore.jks
          KEYSTORE_PASSWORD: ${{ secrets.KEYSTORE_PASSWORD }}
          KEY_ALIAS: ${{ secrets.KEY_ALIAS }}
          KEY_PASSWORD: ${{ secrets.KEY_PASSWORD }}

      - name: Upload Signed APK
        uses: actions/upload-artifact@v4
        with:
          name: app-release-signed
          path: app/build/outputs/apk/release/app-release.apk
```

---

## Distribution Options

### Option 1: GitHub Releases (Current)
✅ **Pros**: Free, automatic, version control
❌ **Cons**: Users need to enable "Unknown Sources"

**Current Status**: ✅ Already set up and working!

### Option 2: Google Play Store
✅ **Pros**: Official distribution, automatic updates
❌ **Cons**: $25 one-time fee, review process

**Steps**:
1. Create Google Play Developer account ($25)
2. Sign your APK (see above)
3. Create app listing
4. Upload signed APK
5. Submit for review

### Option 3: Direct Distribution
✅ **Pros**: Full control, no fees
❌ **Cons**: Manual updates, security warnings

**Steps**:
1. Build signed APK
2. Host on your server/cloud storage
3. Share download link
4. Users install manually

### Option 4: Alternative App Stores
- Amazon Appstore
- Samsung Galaxy Store
- F-Droid (for open source)

---

## Troubleshooting

### Build Fails on GitHub Actions

**Problem**: Gradle build fails with "SDK not found"
**Solution**: Already handled! JDK 17 is automatically installed.

**Problem**: "Permission denied" on gradlew
**Solution**: Already handled! Workflow sets execute permissions.

**Problem**: Build succeeds but no APK
**Solution**: Check the "Artifacts" section in the workflow run.

### APK Installation Fails

**Problem**: "App not installed" error
**Solution**:
1. Enable "Install from Unknown Sources"
2. Settings → Security → Unknown Sources → Enable

**Problem**: "Parsing error"
**Solution**:
1. Re-download the APK (may be corrupted)
2. Ensure Android 7.0+ (API 24+)

### Signing Issues

**Problem**: "Keystore password incorrect"
**Solution**:
1. Double-check your GitHub secrets
2. Regenerate keystore if forgotten

**Problem**: "Key alias not found"
**Solution**:
1. Verify alias with: `keytool -list -keystore football-predictor.keystore`
2. Update GitHub secret with correct alias

---

## Current Deployment Status

### ✅ What's Working Now

1. **Automatic Builds**: Every push builds APK
2. **GitHub Actions**: Workflows configured and ready
3. **Debug APKs**: Available in Actions → Artifacts
4. **Release Workflow**: Tag-based releases working

### 📋 What You Need to Do

1. **Push a tag** to create your first release:
   ```bash
   git tag -a v1.0.0 -m "First release"
   git push origin v1.0.0
   ```

2. **Download APK** from:
   - Actions tab → Latest run → Artifacts
   - Or Releases tab (after pushing a tag)

3. **(Optional) Set up signing** for production:
   - Follow "APK Signing" section above
   - Add GitHub secrets
   - Push another tag

---

## Testing the Workflow

### Test Build Locally
```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

### Test on GitHub
```bash
git add .
git commit -m "Test GitHub Actions"
git push origin your-branch
# Check Actions tab in GitHub
```

### Create First Release
```bash
git tag v1.0.0
git push origin v1.0.0
# Check Releases tab in GitHub
```

---

## Quick Commands Reference

```bash
# Build debug APK locally
./gradlew assembleDebug

# Build release APK locally
./gradlew assembleRelease

# Clean build
./gradlew clean

# Run tests
./gradlew test

# Check build variants
./gradlew tasks --all | grep assemble

# Create and push release tag
git tag -a v1.0.0 -m "Release 1.0.0"
git push origin v1.0.0

# List all tags
git tag -l

# Delete a tag (local and remote)
git tag -d v1.0.0
git push origin :refs/tags/v1.0.0
```

---

## Resources

- [Android Developer Docs](https://developer.android.com/studio/publish)
- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [APK Signing Guide](https://developer.android.com/studio/publish/app-signing)
- [Google Play Console](https://play.google.com/console)

---

## Support

If you encounter any issues:

1. Check GitHub Actions logs in the Actions tab
2. Review error messages in workflow output
3. Open an issue in the repository
4. Include error logs and workflow run link

---

**🎉 Your app is ready to deploy! Just push a tag to create your first release.**

```bash
git tag -a v1.0.0 -m "Football Predictor - First Release"
git push origin v1.0.0
```

Then go to the **Releases** section in GitHub to download your APK! ⚽
