# Code & Coffee

A small Android coffee-shop app prototype. Browse the menu, customize a drink, and save your preferred app appearance.

## What's inside

- Browse coffee by category
- View drink details and choose a size and toppings
- Add customized drinks to an in-memory cart and mark favorites
- Toggle dark mode and save app preferences

> Cart and favorites are session-only. The notification setting is a saved preference; notifications are not currently sent.

## Run it

**Requirements:** Android Studio, JDK 17, and Android SDK 34.

1. Clone the repository and open it in Android Studio.
2. Install Android SDK 34 when prompted and let Gradle sync.
3. Run the `app` configuration on an Android 7.0+ device or emulator.

Build a debug APK from the project root:

```bash
./gradlew assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## Tech

Java · AndroidX · Material Components · ViewBinding · ViewModel/LiveData

`minSdk`: 24 · `targetSdk`: 34

## License

No license has been specified.
