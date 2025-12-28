# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

YuyanIme (语燕输入法) is a Chinese Pinyin Input Method Editor for Android. It is built on the Rime engine with a custom UI/UX layer, focusing on privacy (no network permissions, completely offline), minimal permissions, and ease of use.

## Build Commands

```bash
# Clone with submodules
git clone git@github.com:gurecn/YuyanIme.git
git submodule update --init --recursive

# Build APK variants
./gradlew assembleOnlineRelease     # Online release (com.nanguiyu.ime.online.release)
./gradlew assembleOfflineRelease    # Offline release (com.nanguiyu.ime.offline.release)
./gradlew assembleOnlineDebug       # Online debug
./gradlew assembleOfflineDebug      # Offline debug

# Build SDK AAR
./gradlew :yuyansdk:makeaar

# Run tests
./gradlew test

# Clean build
./gradlew clean
```

Output APKs are named: `salesIme_{timestamp}_{flavor}_{buildType}.apk`

## Architecture

### Module Structure

- **app/** - Thin application wrapper containing only `BaseApplication.kt`
  - Initializes crash handler and launches `Launcher.instance.initData()`
  - Depends on yuyansdk for all functionality

- **yuyansdk/** - Core IME implementation library (git submodule)
  - Contains all keyboard logic, UI, and native libraries
  - Built as Android library that can be reused

### Key Source Packages (in yuyansdk)

**Input Engine (`com.yuyan.inputmethod/`)**
- `RimeEngine.kt` - Main Rime engine wrapper
- `HWEngine.kt` - Handwriting recognition engine
- `core/Kernel.kt`, `core/Rime.kt` - Rime kernel bindings
- `util/T9PinYinUtils.kt` - Nine-key T9 pinyin processing
- `util/QwertyPinYinUtils.kt` - Full keyboard pinyin
- `util/DoublePinYinUtils.kt` - Double pinyin (multiple schemas)

**IME Module (`com.yuyan.imemodule/`)**
- `service/ImeService.kt` - Main InputMethodService implementation
- `keyboard/InputView.kt` - Primary keyboard view
- `keyboard/KeyboardManager.kt` - Keyboard state management
- `keyboard/container/` - Different keyboard type containers
- `prefs/AppPrefs.kt` - Central preference store
- `prefs/behavior/` - Feature flags and input mode configurations
- `database/` - Room database for user data (phrases, themes)

### Native Libraries

Located in `yuyansdk/libs/` - core input processing:
- `libyuyanime.so` - Main IME engine
- `libhandwriting.so` - Handwriting recognition
- `libhwInterface.so` - Hardware interface
- `libSogouShell.so` - Sogou integration
- `libgpen_handwriter.so` - Additional handwriting

### Build Flavors

- **online** - Cloud-capable variant (buildConfigField `offline=false`)
- **offline** - Standalone variant (buildConfigField `offline=true`)

Each flavor has its own manifest and JNI libs under `yuyansdk/src/{online,offline}/`

## Development Environment

- JDK 17 (OpenJDK 17.0.11)
- Android Gradle Plugin 8.3.2
- Kotlin 1.9.22 with KSP 2.0.0
- minSdk 23, targetSdk 36 (app), 35 (SDK)
- Room 2.6.1 for database
- Splitties for DSL views

## Input Methods Supported

- Full pinyin: Nine-key T9, QWERTY
- Double pinyin: Xiaohe, Smart ABC, Ziran, Ziguang, Microsoft, Sogou, Luan Xu 17
- Handwriting and stroke-based input
- English input with intelligent suggestions
- Emoji and special symbols

## Signing

Release builds require `keystore/keystore.properties` with:
- storeFile, storePassword, keyAlias, keyPassword
