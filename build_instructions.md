# Build Instructions for Portfolio Dashboard App

## Prerequisites

Before building the app, ensure you have the following installed:

1. **Android Studio** (Arctic Fox or later)
   - Download from: https://developer.android.com/studio
   - Install with default settings

2. **Java Development Kit (JDK) 11 or later**
   - Android Studio usually includes this
   - Verify with: `java -version`

3. **Android SDK**
   - Minimum SDK: API 24 (Android 7.0)
   - Target SDK: API 34 (Android 14)
   - Compile SDK: API 34

## Setup Instructions

### 1. Import Project
1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the `PortfolioDashboard` folder
4. Click "OK" to import

### 2. Sync Dependencies
1. Android Studio will automatically start syncing
2. If not, click "Sync Now" in the notification bar
3. Wait for all dependencies to download (may take a few minutes)

### 3. Configure SDK
1. Go to `File > Project Structure`
2. Under "Project", set:
   - Gradle Version: 8.2
   - Android Gradle Plugin Version: 8.2.2
3. Under "Modules > app", verify:
   - Compile SDK Version: 34
   - Build Tools Version: 34.0.0

## Building the App

### Debug Build (for testing)
```bash
# Using command line
./gradlew assembleDebug

# Or in Android Studio
Build > Make Project (Ctrl+F9)
```

### Release Build (for distribution)
```bash
# Using command line
./gradlew assembleRelease

# Or in Android Studio
Build > Generate Signed Bundle/APK
```

## Running the App

### On Emulator
1. Create an AVD (Android Virtual Device):
   - Tools > AVD Manager
   - Create Virtual Device
   - Choose a device (Pixel 6 recommended)
   - Select API 34 system image
   - Finish setup

2. Run the app:
   - Click the green "Run" button
   - Or press Shift+F10

### On Physical Device
1. Enable Developer Options:
   - Settings > About Phone
   - Tap "Build Number" 7 times
   - Go back to Settings > Developer Options
   - Enable "USB Debugging"

2. Connect device via USB
3. Click "Run" in Android Studio
4. Select your device from the list

## Troubleshooting

### Common Issues

#### Gradle Sync Failed
- Check internet connection
- Try: `File > Invalidate Caches and Restart`
- Delete `.gradle` folder and sync again

#### Build Failed
- Clean project: `Build > Clean Project`
- Rebuild: `Build > Rebuild Project`
- Check for typos in package names

#### App Crashes on Launch
- Check Logcat for error messages
- Verify all dependencies are properly imported
- Ensure minimum SDK requirements are met

### Performance Tips
- Use a physical device for best performance
- Close other applications while building
- Increase Android Studio memory allocation:
  - Help > Edit Custom VM Options
  - Add: `-Xmx4g` (for 4GB RAM allocation)

## Project Structure Overview

```
PortfolioDashboard/
├── app/
│   ├── build.gradle                 # App-level dependencies
│   ├── proguard-rules.pro          # ProGuard configuration
│   └── src/main/
│       ├── AndroidManifest.xml     # App manifest
│       ├── java/com/portfolio/dashboard/
│       │   ├── data/               # Data models and repositories
│       │   ├── di/                 # Dependency injection
│       │   ├── ui/                 # UI components and screens
│       │   ├── MainActivity.kt     # Main activity
│       │   └── PortfolioApplication.kt
│       └── res/                    # Resources (strings, colors, etc.)
├── build.gradle                    # Project-level configuration
├── settings.gradle                 # Project settings
├── gradle.properties              # Gradle properties
└── README.md                       # Project documentation
```

## Customization Guide

### Changing Colors
Edit `app/src/main/java/com/portfolio/dashboard/ui/theme/Color.kt`:
```kotlin
val PrimaryBlue = Color(0xFF007AFF)  // Change to your brand color
val SuccessGreen = Color(0xFF34C759) // Customize success color
```

### Modifying App Name
Edit `app/src/main/res/values/strings.xml`:
```xml
<string name="app_name">Your App Name</string>
```

### Adding App Icon
1. Right-click `app/src/main/res`
2. Select `New > Image Asset`
3. Choose "Launcher Icons (Adaptive and Legacy)"
4. Upload your icon image
5. Configure and generate

### Connecting to Real API
1. Update `MockDataRepository.kt` to use real API endpoints
2. Add network security configuration if needed
3. Handle authentication tokens
4. Implement proper error handling

## Next Steps

1. **Test thoroughly** on different devices and screen sizes
2. **Add real data sources** by implementing actual API calls
3. **Implement push notifications** using Firebase Cloud Messaging
4. **Add analytics tracking** with Firebase Analytics
5. **Optimize performance** using Android profiling tools
6. **Prepare for Play Store** by following publishing guidelines

## Support

If you encounter any issues:
1. Check the Android Studio logs (Logcat)
2. Verify all dependencies are up to date
3. Ensure your development environment meets the prerequisites
4. Try cleaning and rebuilding the project

Happy coding! 🚀

