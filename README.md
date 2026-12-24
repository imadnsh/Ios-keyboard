# iOS Keyboard — clean source rebuild

An Android input method implemented as inspectable Kotlin source with an iOS-inspired appearance. This is a clean reimplementation, not a byte-for-byte decompilation or a claim of exact feature parity with the original APK.

## Implemented

- English QWERTY and Arabic layouts, switched from the globe key
- Shift and caps-lock controls
- Number and symbol layouts
- Emoji picker with categories (faces, animals, food, activities, hearts)
- Backspace with selected-text handling and editor-aware Enter behavior
- Quick action row (copy, undo, redo, settings; support depends on the focused app)
- Five keyboard themes: Light, Dark, Blue, Pink, Mint
- Optional keyboard haptic feedback
- Settings screen to enable/select the IME
- In-app keyboard test field
- GitHub Actions workflow for building a debug APK

## Build and install

Push to `main` or run the **Build APK** workflow manually. Download the `ios-keyboard-debug-apk` artifact and install the debug APK. Then open Android Settings → Languages & input → On-screen keyboard, enable **iOS Keyboard**, and select it from the keyboard picker.

## Privacy and security

- No `INTERNET` permission is declared; this build does not make network requests or download font files.
- Typed characters are sent to the focused field using Android's `InputConnection`.
- Keyboard themes and haptic preference are stored locally in app preferences.
- Emoji glyph appearance is supplied by the device/app displaying them. This keyboard does not change the device-wide emoji font.
- An input method can observe text typed while it is active. Enable only keyboards you trust; this source is designed to be inspectable.

## Reconstruction notes

This repo implements core keyboard features as clean source. Features not currently implemented include voice input, clipboard history, personalized dictionary/autocorrect, custom emoji-font installation/download, and exact parity with the original settings screens. Proprietary APK code/assets and remote downloader behavior are not copied.
