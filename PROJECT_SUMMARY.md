# Football Score Predictor - Project Summary

## 📱 What is This App?

A complete Android application for predicting Premier League football match scores, built specifically for Indian users with automatic timezone conversion and a competitive leaderboard system.

## ✨ Key Features

### For Users
1. **Simple Login** - Just name and email, no password needed
2. **Team Selection** - Choose your favorite Premier League team
3. **Score Predictions** - Predict scores for upcoming weekend matches
4. **Smart Scoring** - Earn 10/7/3 points based on accuracy
5. **Live Rankings** - Compete with friends on the leaderboard
6. **Timezone Magic** - Match times automatically shown in India time

### Technical Features
- Fully functional offline (no backend required)
- Modern Material Design 3 UI
- Dark mode support
- Persistent user sessions
- Editable predictions until match starts
- Automatic point calculation

## 📂 Project Structure

```
Football-score-predictor/
├── app/
│   ├── src/main/
│   │   ├── java/com/footballpredictor/
│   │   │   ├── data/
│   │   │   │   ├── Models.kt           # Data classes (User, Match, Prediction)
│   │   │   │   ├── DataStore.kt        # User preferences storage
│   │   │   │   └── Repository.kt       # Data management & business logic
│   │   │   ├── ui/
│   │   │   │   ├── screens/
│   │   │   │   │   ├── LoginScreen.kt
│   │   │   │   │   ├── TeamSelectionScreen.kt
│   │   │   │   │   ├── PredictionsScreen.kt
│   │   │   │   │   ├── RankingsScreen.kt
│   │   │   │   │   ├── RulesScreen.kt
│   │   │   │   │   └── MainScreen.kt
│   │   │   │   └── theme/
│   │   │   │       └── Theme.kt        # Material Design 3 theme
│   │   │   ├── MainActivity.kt         # App entry point
│   │   │   └── MainViewModel.kt        # MVVM ViewModel
│   │   ├── res/                        # Resources (layouts, strings, icons)
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts                # App-level build config
│   └── proguard-rules.pro
├── gradle/                             # Gradle wrapper files
├── build.gradle.kts                    # Project-level build config
├── settings.gradle.kts
├── gradle.properties
├── .gitignore
├── README.md                           # Main documentation
├── BUILD_GUIDE.md                      # Detailed build instructions
├── FEATURES.md                         # Complete feature list
└── PROJECT_SUMMARY.md                  # This file
```

## 🛠️ Technology Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| UI Framework | Jetpack Compose |
| Architecture | MVVM |
| Async | Kotlin Coroutines & Flow |
| Storage | DataStore Preferences |
| Design | Material Design 3 |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |
| Build System | Gradle (Kotlin DSL) |

## 🎯 How It Works

### User Flow
```
1. Launch App
   ↓
2. Login Screen (name + email)
   ↓
3. Team Selection (if new user)
   ↓
4. Main App with 3 Tabs:
   - Predictions: Make/edit predictions
   - Rankings: View leaderboard
   - Rules: Learn how to play
```

### Data Flow
```
User Input → ViewModel → Repository → DataStore/Memory
                ↓
         State Flow ← UI Update
```

### Scoring Logic
```kotlin
Exact Score (2-1 → 2-1)         = 10 points
Correct Result (2-0 → 3-1)      = 7 points  // Both home wins
One Score Correct (2-1 → 2-3)   = 3 points  // Home score matches
Wrong Prediction                = 0 points
```

### Timezone Conversion
```
England Time (BST/GMT)
    ↓ [Automatic Conversion]
India Time (IST) = England Time + 4.5 to 5.5 hours
    ↓
Display to User with "(India Time)" label
```

## 📊 Sample Data

The app comes pre-loaded with 10 sample matches:

**Saturday Matches:**
- Arsenal vs Chelsea (12:30 PM England time)
- Liverpool vs Manchester United (2:30 PM)
- Manchester City vs Tottenham (4:30 PM)
- Newcastle vs Brighton (6:30 PM)
- West Ham vs Aston Villa (8:30 PM)

**Sunday Matches:**
- Everton vs Fulham (2:00 PM)
- Wolves vs Brentford (4:00 PM)
- Crystal Palace vs Bournemouth (6:00 PM)
- Burnley vs Sheffield United (8:00 PM)
- Nottingham Forest vs Luton Town (10:00 PM)

*Note: Matches are generated for the upcoming weekend from the current date.*

## 🚀 Quick Start

### Prerequisites
- Android Studio (latest version)
- JDK 17 or later
- Android SDK Platform 34

### Build Steps
```bash
# Clone or download the repository
cd Football-score-predictor

# Option 1: Android Studio
# Open project in Android Studio
# Build → Build Bundle(s) / APK(s) → Build APK(s)

# Option 2: Command Line
./gradlew assembleDebug

# APK location:
# app/build/outputs/apk/debug/app-debug.apk
```

### Installation
```bash
# Connect Android device via USB
adb install app/build/outputs/apk/debug/app-debug.apk

# Or manually copy APK to device and install
```

## 📝 Code Highlights

### Key Files to Understand

1. **Repository.kt** (180 lines)
   - All business logic
   - Scoring calculation
   - Match and prediction management
   - Sample data generation

2. **MainViewModel.kt** (90 lines)
   - MVVM pattern implementation
   - State management
   - User session handling

3. **PredictionsScreen.kt** (190 lines)
   - Match display with cards
   - Timezone conversion
   - Prediction input and validation
   - Deadline enforcement

4. **RankingsScreen.kt** (80 lines)
   - Leaderboard display
   - Multi-factor sorting
   - User highlighting

## 🎨 UI Components

### Screens (6)
1. LoginScreen - Name and email input
2. TeamSelectionScreen - Favorite team picker
3. PredictionsScreen - Match predictions
4. RankingsScreen - Leaderboard
5. RulesScreen - How to play
6. MainScreen - Tab navigation

### Key UI Elements
- **OutlinedTextField** - User input
- **Card** - Match and ranking display
- **LazyColumn** - Scrollable lists
- **NavigationBar** - Bottom tabs
- **TopAppBar** - User greeting
- **Button** - Actions

## 🧪 Testing Checklist

- [ ] App installs successfully
- [ ] Login with new user works
- [ ] Team selection saves correctly
- [ ] Returning user auto-logs in
- [ ] All 10 matches display
- [ ] Match times show in India timezone
- [ ] Can enter predictions (0-20 range)
- [ ] Predictions save successfully
- [ ] Can edit predictions before deadline
- [ ] Cannot edit after match start time
- [ ] Rankings show all users sorted correctly
- [ ] Current user highlighted in rankings
- [ ] Rules screen displays all sections
- [ ] Bottom navigation works
- [ ] Dark mode toggles correctly
- [ ] App survives rotation
- [ ] Data persists after app restart

## 📈 Metrics

- **Lines of Code**: ~1,200
- **Number of Files**: 20+ source files
- **APK Size**: ~5-10 MB
- **Build Time**: 2-5 minutes
- **Min Memory**: 512 MB RAM
- **Supported Devices**: Phones and tablets

## 🔐 Permissions Required

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

*Note: Currently not used as app works offline, but included for future API integration.*

## 🎓 Learning Resources

This project demonstrates:
- Jetpack Compose UI
- MVVM architecture
- Kotlin Coroutines
- StateFlow for reactive UI
- DataStore for persistence
- Material Design 3
- Navigation components
- Timezone handling
- Custom business logic

Perfect for:
- Android development beginners
- Jetpack Compose learners
- MVVM pattern practice
- Kotlin enthusiasts

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Build fails | See BUILD_GUIDE.md |
| APK not installing | Enable "Unknown Sources" |
| Gradle sync error | Update Android Studio |
| SDK not found | Install Android SDK Platform 34 |
| Icons missing | Rebuild project |

## 🔮 Future Enhancements

**High Priority:**
- Live match data API integration
- Push notifications for deadlines
- User account cloud backup

**Medium Priority:**
- Private leagues with friends
- Historical statistics
- Performance analytics

**Low Priority:**
- Multiple league support
- Social sharing
- Achievement system

See FEATURES.md for complete roadmap.

## 📄 Documentation Files

1. **README.md** - Overview and quick start
2. **BUILD_GUIDE.md** - Detailed build instructions
3. **FEATURES.md** - Complete feature documentation
4. **PROJECT_SUMMARY.md** - This file

## 🤝 Contributing

This is a complete, ready-to-use project. You can:
- Use it as-is
- Customize for your needs
- Add new features
- Improve the UI
- Integrate with real APIs

## 📞 Support

For issues:
1. Check BUILD_GUIDE.md for build problems
2. Review FEATURES.md for feature questions
3. Read inline code comments
4. Create an issue in the repository

## ⚖️ License

Open source - free to use, modify, and distribute.

## 🎉 Credits

- Built with ❤️ for football prediction enthusiasts
- Designed for Indian users
- Premier League team data
- Material Design by Google
- Jetpack Compose by Google

---

**Ready to build?** See BUILD_GUIDE.md for step-by-step instructions!

**Ready to use?** Install the APK and start predicting!

**Version**: 1.0.0 | **Status**: Complete ✅
