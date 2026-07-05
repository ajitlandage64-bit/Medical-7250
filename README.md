# MedStore ERP — Foundation (Step 1 of 9)

Android Medical Store ERP built with Kotlin + Jetpack Compose + Material 3.

## What's in this step

This is the **foundation only** — the scaffolding every module (Dashboard,
Inventory, Billing/POS, Purchase, Customers, Suppliers, Reports, Accounting,
Settings) will be built on top of:

- **Gradle setup**: Kotlin DSL, version catalog (`gradle/libs.versions.toml`), AGP 8.5.2, Kotlin 2.0.20, compileSdk/targetSdk 35, minSdk 26.
- **MVVM**: `ViewModel` + `StateFlow` pattern established in `DashboardViewModel` / `MainActivityViewModel`.
- **Hilt DI**: `MedStoreApplication` (`@HiltAndroidApp`), `di/DatabaseModule`, `di/DispatchersModule`, `di/WorkManagerModule`.
- **Room**: `AppDatabase` with a real `AppSettingsEntity`/`AppSettingsDao`/`SettingsRepository` (store profile, invoice numbering, theme prefs, backup timestamps) — every later module's entities plug into this same database.
- **Navigation Compose**: `Screen.kt` defines all 9 routes; `NavGraph.kt` wires them; `MedStoreApp.kt` adds the bottom navigation bar.
- **Coroutines/StateFlow**: dispatcher qualifiers (`@IoDispatcher` etc.) ready for repositories.
- **WorkManager**: Hilt-integrated `Configuration.Provider` wiring (no workers yet — the first one, a backup worker, arrives with the Backup & Restore feature).
- **Material 3 theme**: full light/dark color schemes, typography, shapes, optional dynamic color.
- **Barcode scanner / PDF / CSV / backup dependencies**: declared in the version catalog and `app/build.gradle.kts` now, so later steps don't need Gradle changes — only new code.

Every module screen (`ui/screens/<module>/...Screen.kt`) currently renders a
real, compiling placeholder with its own Scaffold/TopAppBar. They'll be
replaced module-by-module in the following steps without touching navigation.

## Opening the project

1. Open the `MedStoreERP/` folder in Android Studio (Koala/2024.1+ recommended for AGP 8.5.2 / Kotlin 2.0).
2. Let Android Studio sync Gradle — on first sync it will generate `gradle/wrapper/gradle-wrapper.jar` for you (this binary isn't included here; it's regenerated automatically, or you can run `gradle wrapper` once if you have Gradle installed locally).
3. Run the `app` configuration on an emulator or device (minSdk 26 / Android 8.0+).

## Project structure

```
MedStoreERP/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/medstore/erp/
│       │   ├── MedStoreApplication.kt
│       │   ├── MainActivity.kt
│       │   ├── MainActivityViewModel.kt
│       │   ├── di/                     (Hilt modules)
│       │   ├── data/local/             (Room database, entity, dao, converters)
│       │   ├── data/repository/        (SettingsRepository)
│       │   ├── navigation/             (Screen routes + NavGraph)
│       │   ├── ui/theme/               (Material 3 theme)
│       │   ├── ui/screens/<module>/    (one package per ERP module)
│       │   └── ui/MedStoreApp.kt       (root Scaffold + bottom nav)
│       └── res/
├── gradle/libs.versions.toml
├── settings.gradle.kts
└── build.gradle.kts
```

## Next steps

- **Step 2**: Dashboard KPIs + Inventory Management module (entities, DAO, repository, ViewModel, Compose UI, low-stock alerts).
- **Step 3**: Billing/POS with barcode scanner integration and PDF invoice generation.
- **Step 4+**: Purchase → Customers → Suppliers → Reports → Accounting → Settings (backup/restore, CSV import), each wired into this same foundation.
