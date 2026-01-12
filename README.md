# SMSLY Android App

Native Android application for the SMSLY CPaaS platform built with Kotlin and Jetpack Compose.

## Features

- **19 Product Workstations** with exhaustive Tab-based navigation
- **Material 3 Design** with dynamic theming
- **Hilt Dependency Injection**
- **Navigation Compose** for seamless navigation
- **Dark/Light Mode** support

## Products

| Category       | Products                                       |
| -------------- | ---------------------------------------------- |
| Messaging      | SMS, WhatsApp, MMS, RCS, Email                 |
| Voice & Video  | Voice, Video                                   |
| Verification   | OTP Verification, Silent OTP                   |
| Infrastructure | Numbers, Analytics                             |
| Engagement     | Marketing, Automation, Live Chat, CRM, Surveys |
| AI             | Conversational AI                              |
| Commerce       | Payments, Invoices                             |

## Tech Stack

- **Language**: Kotlin 1.9+
- **UI**: Jetpack Compose (Material 3)
- **DI**: Hilt
- **Networking**: Retrofit + OkHttp
- **Async**: Coroutines + Flow
- **Navigation**: Navigation Compose
- **State**: DataStore

## Project Structure

```
app/src/main/java/com/smsly/app/
├── MainActivity.kt
├── SMSLYApplication.kt
├── data/
│   └── model/
│       └── Product.kt
├── ui/
│   ├── navigation/
│   │   └── Navigation.kt
│   ├── screens/
│   │   ├── home/
│   │   │   └── HomeScreen.kt
│   │   ├── products/
│   │   │   ├── ProductsScreen.kt
│   │   │   └── ProductDetailScreen.kt
│   │   └── settings/
│   │       └── SettingsScreen.kt
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
```

## Getting Started

1. Open in Android Studio Hedgehog (2023.1.1) or later
2. Sync Gradle files
3. Run on emulator or device (API 26+)

## Build

```bash
./gradlew assembleDebug
```

## License

Proprietary - SMSLY Cloud
