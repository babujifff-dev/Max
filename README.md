# Max Android Assistant

Max is an Android voice & AI companion app built with Kotlin and Jetpack Compose.

## Build Debug APK

### Option 1: Direct from AI Studio
Open the **Settings / Export** menu in AI Studio to generate the APK/AAB directly or download the project as a ZIP.

### Option 2: Automatic APK on GitHub Actions
1. Install and authorize the **Google AI Studio GitHub App** on your GitHub account when prompted, then push this project.
2. Open the **Actions** tab in your GitHub repository -> **Android CI** -> download **Max-Debug-APK** from **Artifacts**.

### Option 3: Build Locally from ZIP
```bash
base64 -d debug.keystore.base64 > debug.keystore
chmod +x gradlew
./gradlew assembleDebug --no-daemon
```
Output APK: `app/build/outputs/apk/debug/app-debug.apk`
