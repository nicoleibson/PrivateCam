# PrivateCam - Private IP Camera Android Application

A lightweight Android IP camera application built with Android Studio and CameraX, designed for local network-only operation without cloud dependencies.

## 📱 Overview

PrivateCam transforms your Android device into a private IP camera streamable locally on your network. The application focuses on privacy, resource efficiency, and local-only operation.

## ✨ Features

- **CameraX Integration**: Modern, efficient camera API preventing memory leaks
- **Minimal Permissions**: Only camera + network permissions required
- **Local Network Focus**: Designed for LAN-only operation, no cloud dependencies
- **Compose UI**: Modern declarative UI toolkit
- **Low-Resource Optimized**: Efficient camera handling for devices with limited resources
- **Runtime Permission Handling**: Proper camera permission flow

## 🛠️ Project Structure

```
PrivateCam/
├── build.gradle.kts          # Project configuration with CameraX dependencies
├── settings.gradle.kts       # Gradle multi-module setup
├── gradle/                   # Gradle wrapper configuration
├── app/
│   ├── src/main/AndroidManifest.xml  # Permissions and activity configuration
│   ├── src/main/res/                   # Resources and layout files
│   │   ├── values/strings.xml          # App strings ("PrivateCam")
│   │   ├── values/themes.xml           # Custom theme (Theme.PrivateCam)
│   │   └── layout/activity_main.xml   # Camera preview layout
│   └── src/main/kotlin/com/privatecam/
│       ├── MainActivity.kt           # Main activity with CameraX integration
│       └── ui/theme/Theme.kt         # Compose theme configuration
```

## 📋 Prerequisites

- **Android Studio** (version 2024.3.2 or later recommended)
- **JDK 17+** (included with Android Studio)
- **Android SDK** at `/home/onion/Android/Sdk`
- **Android Device** with USB debugging enabled
- **Git** for version control

## 🚀 Getting Started

### 1. Open Project in Android Studio

```bash
# Navigate to project directory
cd /home/onion/Documentos/CamIP/PrivateCam

# Open Android Studio and select "Open"
# Navigate to: /home/onion/Documentos/CamIP/PrivateCam
```

### 2. Gradle Sync

1. Wait for "Gradle Sync" to complete (bottom right status bar)
2. Click "Sync Now" if needed
3. Android Studio will download CameraX dependencies automatically

### 3. Build the APK

```bash
# Menu: Build → Build APK(s)
# Or: Build → Build Bundle(s) → Build APK(s)

# Output location:
app/build/outputs/debug/app-debug.apk
```

### 4. Install on Device

```bash
# Enable USB debugging on Android device
adb devices

# Install the application
adb install app/build/outputs/debug/app-debug.apk
```

## 🔧 Customization for Private IP Camera

### Adding Motion Detection

The system has OpenCV libraries available:

```bash
# Locate OpenCV libraries
find /usr -name "libopencv*" -type f 2>/dev/null | head -10
```

### Local Network Streaming Configuration

The app is designed for LAN-only operation:
- Internet permission used for local streaming only
- Can bind to WiFi only in Android settings
- No cloud endpoints configured by default

### Adding Password Protection

Modify `MainActivity.kt` to use `SharedPreferences` for credentials.

### QR Code Generation

Generate QR codes with local IP address for easy connection sharing.

## 📱 Usage

1. Install APK on Android device
2. Grant camera permission when prompted
3. Camera preview will display the device's camera feed
4. On the same LAN, configure streaming endpoints as needed
5. Adjust settings for WiFi-only operation in Android preferences

## 🛡️ Security & Privacy

- **Local-Only Operation**: No data leaves your local network
- **Minimal Permissions**: Only essential permissions requested
- **No Cloud Dependencies**: Self-contained application
- **Consider Adding**: TLS/HTTPS for external access, authentication for stream protection

## 🛠️ Development Commands

```bash
# Clean and rebuild
cd PrivateCam
./gradlew clean assembleDebug

# View build outputs
ls -la app/build/outputs/debug/

# Check installed permissions
adb permissions com.privatecam

# Run lint checks
./gradlew lint
```

## 📦 APK Distribution

The debug APK is located at:
```
PrivateCam/app/build/outputs/debug/app-debug.apk
```

For release builds:
```
PrivateCam/app/build/outputs/release/app-release.apk
```

## � roadmap

- [x] CameraX integration
- [x] Permission handling
- [x] Compose UI preview
- [ ] RTSP/MJPEG streaming protocol
- [ ] Motion detection with OpenCV
- [ ] Password protection
- [ ] QR code connection sharing
- [ ] WiFi-only binding configuration

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the Apache License 2.0 - see the LICENSE file for details.

## 📞 Contact

- **Project**: PrivateCam - Private IP Camera Application
- **Developed for**: Local network private camera use
- **Resources**: Android Developers Documentation, CameraX Guide