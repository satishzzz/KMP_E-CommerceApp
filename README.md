# FakeStoreKMP

Kotlin Multiplatform (KMP) sample app: **native Android UI (Jetpack Compose)**
and **native iOS UI (SwiftUI)**, sharing Clean Architecture Domain/Data/ViewModel
code, with the shared `ViewModel`s exposed to Swift via **SKIE**.

Data source: [Fake Store API](https://fakestoreapi.com) (`/products`, `/products/{id}`).

## Project layout

```
FakeStoreKMP/
├── shared/            Kotlin Multiplatform module (Domain, Data, Presentation, DI)
│   └── src/
│       ├── commonMain/   domain + data + presentation (ViewModels) + DI wiring
│       ├── androidMain/  Ktor OkHttp engine
│       └── iosMain/      Ktor Darwin engine + IosKoinHelper (Swift-facing DI facade)
├── androidApp/         Android app (Jetpack Compose + Navigation Compose)
└── iosApp/             iOS app (SwiftUI + NavigationStack)
```

### Clean Architecture layers (all in `shared/src/commonMain`)

- **domain/** — `Product` entity, `ProductRepository` interface, `GetProductsUseCase`,
  `GetProductDetailUseCase`. Pure Kotlin, no platform or framework dependency.
- **data/** — `ProductDto` (Fake Store API JSON shape), `ProductApi` (Ktor client),
  `ProductRepositoryImpl` (maps DTO → domain model).
- **presentation/** — `ProductListViewModel` / `ProductDetailViewModel` (androidx
  multiplatform `ViewModel`), each with a sealed `UiState` (`Loading` / `Success` / `Error`).
- **di/** — Koin modules wiring all of the above; `initKoin()` is the single entry
  point called from both Android (`Application.onCreate`) and iOS (`IosKoinHelper.doInitKoin()`).

Navigation is intentionally **not** shared — it stays 100% native (Navigation
Compose on Android, `NavigationStack` on iOS). Only the `studentId`/`productId`
is passed into the shared `ProductDetailViewModel` at creation time via Koin's
parameterized factory.

## Prerequisites

- **Android Studio** Koala (2024.1) or newer, with the Kotlin Multiplatform plugin.
- **Xcode 15+** (for iOS), on macOS.
- JDK 17.

> This project ships **without** the Gradle wrapper jar binary (it can't be
> downloaded in the environment this was generated in). Before building, run
> once from the project root:
> ```
> gradle wrapper --gradle-version 8.7
> ```
> (any local Gradle 8.x install works), or simply open the project in Android
> Studio — it will offer to generate the wrapper for you automatically.

## Run on Android

1. Open the **root folder** (`FakeStoreKMP/`) in Android Studio.
2. Let Gradle sync (first sync will download Kotlin/AGP/Koin/Ktor/SKIE — needs internet).
3. Select the `androidApp` run configuration and hit Run ▶ on an emulator or device.

## Run on iOS

1. From the project root, run once so the KMP framework exists for indexing:
   ```
   ./gradlew :shared:generateDummyFramework
   ```
2. Open `iosApp/iosApp.xcodeproj` in Xcode.
3. Select a simulator and hit Run ▶. The **"Compile Kotlin Framework"** build
   phase (already configured in the project) automatically runs
   `./gradlew :shared:embedAndSignAppleFrameworkForXcode` before every build,
   so the `Shared` framework (with SKIE-generated Swift-friendly APIs) is
   always up to date — no manual steps needed.

   If Xcode ever fails to open the included `.xcodeproj` (e.g. due to an Xcode
   version mismatch), it's simple to recreate: **File → New → Project → iOS App
   (SwiftUI, Swift)**, name it `iosApp`, then drag the existing `iosApp/iosApp`
   source folder into it, and add the same "Compile Kotlin Framework" Run
   Script build phase shown above as the **first** build phase, plus
   `$(SRCROOT)/../shared/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME)`
   to **Framework Search Paths**.

## How SKIE helps here

- `StateFlow<ProductListUiState>` is consumed directly in Swift with
  `for await state in viewModel.uiState { ... }` (Flow → AsyncSequence bridge).
- The `sealed interface ProductListUiState` (`Loading` / `Success` / `Error`)
  is pattern-matched in Swift with `switch onEnum(of: state) { case .loading: ... }`,
  just like a native Swift enum with associated values.
- `object IosKoinHelper` (a Kotlin singleton) is called from Swift as
  `IosKoinHelper.shared.productDetailViewModel(productId:)`.

## Adding a new screen/feature later

1. Add entity + repository method + use case in `domain/`.
2. Add DTO + API call + repository impl in `data/`.
3. Add a `XyzViewModel` + `XyzUiState` in `presentation/`, and register it in
   `di/PresentationModule.kt`.
4. Add a native screen on each platform (Compose screen + Nav Compose route;
   SwiftUI view + wrapper + `navigationDestination`).

No other wiring is required — `initKoin()` and the module structure already
scale to any number of features.

## Navigation stays 100% native per platform. Only the ViewModel + data/domain layers are shared.
By keeping navigation native, the app automatically handles platform-specific behaviors like:
• The Android "Back" button or gesture.
• iOS "Swipe-to-back" gesture and the standard iOS navigation header transitions.
• Deep linking using the standard system APIs for each OS.

