# Indian Law Guide (`com.indianlawguide`)

A fast, 100% offline-first Indian legal reference and on-device AI legal assistant built with **Java**, **Material 3 Indigo**, **Room Database**, and **Navigation Component**.

## ✨ Key Functionality
- **Comprehensive Legal Reference**: Search and browse Indian statutes including **BNS**, **BNSS**, **BSA**, **IPC**, **CrPC**, and **IEA** with cross-references, bookmarks, and offline Room persistence.
- **100% On-Device Legal AI (Zero Third-Party APIs)**:
  - **Offline Legal AI Engine (`AiLegalEngine`)**: Analyzes legal queries locally for topics like Zero FIR (BNSS Sec 173), Women Arrest Protections (BNSS Sec 43(5)), Cyber Fraud & 1930 Golden Hour (IT Act & BNS Sec 318), Traffic & DigiLocker (MV Act), and Tenant/Consumer rights—returning statutory basis and actionable steps.
  - **Private Semantic Structuring (`OpenNyAiSearchHelper` & `OnlineLegalSearchHelper`)**: Runs strictly offline on-device with zero external HTTP calls or third-party data disclosure.
- **Instant Cold Start & Offline Worker**: Launches immediately with zero artificial splash delay; Room database seeding runs asynchronously on `AppDatabase.databaseWriteExecutor`, paired with an offline `DailyLawWorker`.

## 🎨 Theme & Compatibility
- **Unified Material 3 Indigo Theme**: Day/Night palette (`#3B50DF` light / `#8C9EFF` dark) matching the Rooys Soft Tech app suite.
- **Android Compatibility**: `minSdk 26` (Android 8.0) to `targetSdk 35` (Android 15), signed with **v1** and **v2** APK schemes.

## 🛠️ Build & Test
```bash
./gradlew assembleDebug testDebugUnitTest
```
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
