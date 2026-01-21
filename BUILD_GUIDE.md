# Build Guide - Football Score Predictor APK

This guide will help you build the Android APK for the Football Score Predictor app.

## Prerequisites

You need one of the following:

### Option 1: Android Studio (Recommended for beginners)
1. Download and install [Android Studio](https://developer.android.com/studio)
2. During installation, make sure to install:
   - Android SDK
   - Android SDK Platform 34
   - Android Build Tools
   - Android Emulator (optional, for testing)

### Option 2: Command Line Build
1. Install JDK 17 or later
2. Download [Android Command Line Tools](https://developer.android.com/studio#command-tools)
3. Set up Android SDK using sdkmanager

## Building with Android Studio

### Step 1: Open Project
1. Launch Android Studio
2. Click "Open" or "Open an Existing Project"
3. Navigate to the `Football-score-predictor` folder
4. Click "OK"

### Step 2: Sync Gradle
1. Android Studio will automatically start syncing Gradle
2. Wait for the sync to complete (may take a few minutes)
3. If prompted to update Gradle or dependencies, click "Update"

### Step 3: Build APK

#### For Debug APK (for testing):
1. Go to **Build → Build Bundle(s) / APK(s) → Build APK(s)**
2. Wait for the build to complete
3. Click "locate" in the notification to find the APK
4. APK location: `app/build/outputs/apk/debug/app-debug.apk`

#### For Release APK (for distribution):
1. Go to **Build → Generate Signed Bundle / APK**
2. Select **APK** and click **Next**
3. Create a new keystore or use an existing one:
   - **Key store path**: Choose a location and filename (e.g., `my-release-key.jks`)
   - **Password**: Create a strong password
   - **Key alias**: Enter an alias (e.g., `my-key-alias`)
   - **Validity**: 25 years (recommended)
   - Fill in the certificate information
4. Click **Next**
5. Select **release** build variant
6. Check **V1 (Jar Signature)** and **V2 (Full APK Signature)**
7. Click **Finish**
8. APK location: `app/build/outputs/apk/release/app-release.apk`

## Building from Command Line

### Step 1: Set Up Environment

```bash
# Set ANDROID_HOME (adjust path based on your installation)
export ANDROID_HOME=$HOME/Android/Sdk
export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
```

### Step 2: Make gradlew Executable

```bash
chmod +x gradlew
```

### Step 3: Build Debug APK

```bash
./gradlew assembleDebug
```

Output: `app/build/outputs/apk/debug/app-debug.apk`

### Step 4: Build Release APK

First, create a keystore:

```bash
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
```

Then create `keystore.properties` in the project root:

```properties
storePassword=YOUR_KEYSTORE_PASSWORD
keyPassword=YOUR_KEY_PASSWORD
keyAlias=my-key-alias
storeFile=my-release-key.jks
```

Update `app/build.gradle.kts` to use the keystore (add before `android {}`):

```kotlin
val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}
```

Add to `android { ... }` block:

```kotlin
signingConfigs {
    create("release") {
        keyAlias = keystoreProperties["keyAlias"] as String
        keyPassword = keystoreProperties["keyPassword"] as String
        storeFile = file(keystoreProperties["storeFile"] as String)
        storePassword = keystoreProperties["storePassword"] as String
    }
}

buildTypes {
    getByName("release") {
        signingConfig = signingConfigs.getByName("release")
        // ... existing config
    }
}
```

Build the release APK:

```bash
./gradlew assembleRelease
```

Output: `app/build/outputs/apk/release/app-release.apk`

## Installing the APK

### On Physical Device

1. Enable Developer Options:
   - Go to **Settings → About Phone**
   - Tap **Build Number** 7 times

2. Enable USB Debugging:
   - Go to **Settings → Developer Options**
   - Enable **USB Debugging**

3. Connect device via USB

4. Install using ADB:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Manual Installation

1. Copy the APK to your Android device
2. Enable **Install Unknown Apps** for your file manager:
   - Settings → Apps → Your File Manager → Install Unknown Apps
3. Open the APK file on your device
4. Tap **Install**

## Troubleshooting

### Gradle Sync Failed
- Check internet connection
- File → Invalidate Caches / Restart
- Update Android Studio

### SDK Not Found
- Open SDK Manager (Tools → SDK Manager)
- Install Android SDK Platform 34
- Install Build Tools version 34.0.0 or later

### Build Failed
```bash
# Clean the project
./gradlew clean

# Rebuild
./gradlew assembleDebug
```

### Dependency Issues
- Update Gradle version in `gradle/wrapper/gradle-wrapper.properties`
- Update plugin versions in root `build.gradle.kts`

## Testing the App

### Using Android Emulator

1. Open AVD Manager (Tools → Device Manager)
2. Create a new virtual device:
   - Device: Pixel 6
   - System Image: Android 14 (API 34)
3. Click the play button to launch emulator
4. Click **Run** in Android Studio to install and launch the app

### Manual Testing Checklist

- [ ] App launches successfully
- [ ] Login screen accepts name and email
- [ ] Team selection works
- [ ] Custom team name is saved
- [ ] Predictions screen shows matches
- [ ] Match times display in India timezone
- [ ] Can enter and save predictions
- [ ] Cannot edit predictions after match start time
- [ ] Rankings screen shows leaderboard
- [ ] Rules screen displays correctly
- [ ] App navigation works smoothly

## Distribution

Once you have the release APK:

1. **Direct Distribution**: Share the APK file directly
2. **Google Play Store**: Follow Google's publishing guidelines
3. **Third-party Stores**: Amazon Appstore, Samsung Galaxy Store, etc.

## Next Steps

- Test thoroughly on multiple devices
- Gather user feedback
- Implement backend API for live match data
- Add more features (push notifications, leagues, etc.)

---

For issues or questions, refer to the README.md or create an issue in the repository.
