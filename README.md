# iOS Keyboard (clean source rebuild)

A minimal Android Input Method Editor (IME) with an iOS-inspired visual style. This repository contains original source code and intentionally omits hidden/internal downloads.

## Build

GitHub Actions workflow `Build APK` builds a debug APK on pushes and manual dispatch. Install the artifact, then enable it under Android Settings → Languages & input → On-screen keyboard.

## Privacy

The app has no INTERNET permission and does not fetch remote files. Keyboard input is delivered to the active text field by Android. Avoid entering sensitive information into any third-party keyboard unless you trust it.
