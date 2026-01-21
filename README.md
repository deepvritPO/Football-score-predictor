# Football Score Predictor ⚽

An Android app for predicting Premier League match scores and competing with friends!

## Features

### 🔐 User Authentication
- Simple login with name and email (no password required)
- Select your favorite Premier League team
- Create a custom team name

### ⚽ Match Predictions
- Predict scores for current week's matches
- Edit predictions until match starts
- Automatic timezone conversion (England time → India time)

### 🎯 Scoring System
- **10 points**: Exact score prediction
- **7 points**: Correct result (win/draw/loss) but wrong score
- **3 points**: One team's score correct

### 🏆 Features
- Live leaderboard with all users
- Track your ranking and total points
- Rules section explaining the game
- User-friendly Material Design 3 UI

## Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with ViewModel
- **Data Storage**: DataStore for user preferences
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## Building the App

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34

### Build APK

```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

The APK will be generated in:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

## Installation

1. Enable "Unknown Sources" in your Android device settings
2. Transfer the APK to your device
3. Open and install the APK
4. Launch "Football Score Predictor"

## How to Play

1. **First Time Setup**
   - Enter your name and email
   - Select your favorite Premier League team
   - Create a custom team name

2. **Make Predictions**
   - View upcoming matches with India Standard Time
   - Enter your predicted scores
   - Save predictions before match starts

3. **Earn Points**
   - Points are awarded after matches complete
   - Check the leaderboard to see your rank
   - Compete with friends for the top spot!

4. **Edit Predictions**
   - Change your predictions anytime
   - Deadline: Match start time
   - After deadline, predictions are locked

## Timezone Handling

The app automatically converts match times from England (BST/GMT) to India Standard Time (IST). This ensures Indian users see match times in their local timezone.

**Time Difference**: India is typically 4.5 to 5.5 hours ahead of England

## App Screens

1. **Login Screen**: Enter name and email
2. **Team Selection**: Choose favorite team and custom name
3. **Predictions Tab**: Make and edit predictions
4. **Rankings Tab**: View leaderboard
5. **Rules Tab**: Learn how to play

## Future Enhancements

- Backend integration with live match data API
- Push notifications for match reminders
- Social features (invite friends, private leagues)
- Historical statistics and trends
- Weekly/monthly winner announcements

## License

This project is open source and available for educational purposes.

## Support

For issues or questions, please create an issue in the repository.

---

Made with ⚽ for football prediction enthusiasts!
