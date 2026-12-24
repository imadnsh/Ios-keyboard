# iOS Keyboard — clean source rebuild

An Android IME rebuilt as original, inspectable source with an iOS-inspired visual style. The repository is not a byte-for-byte decompilation of the supplied APK; it is a transparent reimplementation.

## Current implementation

- English QWERTY typing and shift toggle
- Arabic keyboard layout toggle
- Symbol layout toggle
- Emoji panel with common emoji
- Backspace and editor-aware Enter behavior
- Android IME enable / picker settings screen
- GitHub Actions debug APK build

## Build and install

Push to `main` or run the **Build APK** workflow manually. Download the `ios-keyboard-debug-apk` artifact and install the debug APK. Then open Android Settings → Languages & input → On-screen keyboard, enable **iOS Keyboard**, and select it from the keyboard picker.

## Privacy and security

- No `INTERNET` permission is declared; this build does not make network requests or download font files.
- Keyboard text is committed to the focused field using Android's `InputConnection`.
- This initial source rebuild does not yet include clipboard history, voice input, personalized dictionary, sound/vibration controls, custom themes, emoji font downloader, or the full original settings UI. Those are follow-up reconstruction items.
- A keyboard can observe what is typed into fields where it is active. Only enable keyboards you trust; this source is designed to be inspectable.

## Rebuild notes

Original APK strings/resources indicate features such as clipboard history, emoji catalogs, Arabic/English layouts, voice input, custom appearance and sound settings, and a remote emoji-font download. This repo deliberately avoids replicating the remote downloader or shipping extracted proprietary assets. Equivalent functionality can be implemented with locally managed, user-visible assets and explicit permissions.
