<div align="center">

<img src="androidApp/src/main/ic_launcher-playstore.png" alt="Kotlib logo — purple command symbol" width="112" height="112" />

# Kotlib

### The library explorer for Kotlin developers.

**Less searching. More building.**

Discover Kotlin and Compose Multiplatform libraries, understand what they do,<br/>
and find the Gradle dependencies you need — all in one place.

[![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-A78BFA?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/Compose-Multiplatform-67E8C4?style=flat-square&logo=jetpackcompose&logoColor=101116)](https://kotlinlang.org/compose-multiplatform/)
[![License: MIT](https://img.shields.io/badge/License-MIT-7250C6?style=flat-square)](LICENSE)
[![Status: In development](https://img.shields.io/badge/Status-In%20development-626679?style=flat-square)](https://github.com/Kotlib-io/Kotlib/tree/develop)

[Explore the project](#about-kotlib) · [Getting started](#getting-started) · [Library data](https://github.com/Kotlib-io/kotlib-data) · [Contribute](#contributing)

[![GitHub stars](https://img.shields.io/github/stars/Kotlib-io/Kotlib?style=social)](https://github.com/Kotlib-io/Kotlib/stargazers)

</div>

---

## About Kotlib

Finding a Kotlin library should be easier than finding its dependency coordinates.

Developers often switch between GitHub, documentation sites, Maven repositories and search results just to answer a simple question: **What is the right library, and how do I add it to my project?**

Kotlib is an independent, open-source project built around a curated library catalog for the Kotlin ecosystem. Its goal is to make discovering libraries, checking platform support and getting installation instructions a single, focused experience.

Inspired by the discoverability of package catalogs such as pub.dev, Kotlib brings the same idea to Kotlin and Compose Multiplatform — without replacing Maven Central, Google Maven or the original library documentation.

<table>
  <tr>
    <td width="33%" align="center">
      <strong>01 · Discover</strong><br/><br/>
      Find a library by name, category or supported platform.
    </td>
    <td width="33%" align="center">
      <strong>02 · Understand</strong><br/><br/>
      Explore its purpose, versions, examples and alternatives.
    </td>
    <td width="33%" align="center">
      <strong>03 · Build</strong><br/><br/>
      Get the dependency coordinates and return to your code.
    </td>
  </tr>
</table>

## The experience

| | What Kotlib is designed to offer |
| :--- | :--- |
| **Library discovery** | A curated catalog with search, categories and platform information. |
| **Library details** | Publisher, description, version, license, repository and compatibility metadata. |
| **Gradle installation** | Dependency snippets for Kotlin DSL and Gradle version catalogs. |
| **Bilingual content** | English and Persian explanations, designed for both LTR and RTL reading. |
| **Practical examples** | Code examples, library previews, release information and related alternatives. |
| **Offline-friendly design** | A locally cached catalog backed by a versioned JSON API. |
| **No account required** | A focused developer utility, without sign-in or a user database. |

> [!NOTE]
> Kotlib is in active development. The table describes the intended product experience, not a claim that every feature is available today. See the [development status](#development-status) below.

### From discovery to dependency

For example, a library entry can present Ktor's dependency coordinates as a Gradle version catalog:

**`gradle/libs.versions.toml`**

```toml
[versions]
ktor = "3.1.3"

[libraries]
ktor-client-core = { module = "io.ktor:ktor-client-core", version.ref = "ktor" }
```

**`shared/build.gradle.kts`**

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.ktor.client.core)
        }
    }
}
```

This is an illustrative pinned version from the project's starter content, not a latest-version recommendation or a complete Ktor setup. Refer to the library's official documentation for compatible versions and platform-specific engines.

## One shared codebase, multiple platforms

Kotlib uses Kotlin Multiplatform and Compose Multiplatform to share its interface and application logic across targets.

| Target | Application module / entry point |
| :--- | :--- |
| Android | [`androidApp`](androidApp) |
| iOS | [`iosApp`](iosApp) — ARM64 device and simulator |
| Desktop (JVM) | [`desktopApp`](desktopApp) — Windows, macOS and Linux |
| Web (JavaScript) | [`webApp`](webApp) |
| Web (WebAssembly) | [`webApp`](webApp) |

These are configured development targets; they are not an announcement of published app-store or production web releases.

## Technology stack

| Technology | Role |
| :--- | :--- |
| [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) | Shared application logic and platform source sets |
| [Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/) & Material 3 | Declarative UI and design system |
| [Ktor Client](https://ktor.io/) | HTTP communication with the catalog API |
| Kotlinx Coroutines & Serialization | Asynchronous work and JSON processing |
| Room & SQLite | Local persistence dependencies |
| Koin | Dependency injection dependencies |
| Compose Navigation & Lifecycle | Navigation and state-management foundations |
| Gradle & KSP | Build configuration and code generation |

The repository's [version catalog](gradle/libs.versions.toml) is the source of truth for dependency versions. Some of these dependencies are configured ahead of their full integration into the app.

## Project structure

```text
Kotlib/
├── androidApp/                  Android application
├── iosApp/                      Xcode application entry point
├── desktopApp/                  Desktop application
├── webApp/                      JavaScript and WebAssembly entry points
├── shared/
│   └── src/
│       ├── commonMain/
│       │   ├── kotlin/          Shared Kotlin source
│       │   │   └── io/github/kotlib/
│       │   │       ├── core/    Networking foundations
│       │   │       ├── data/    DTOs
│       │   │       └── ui/      Components and theme
│       │   └── composeResources/
│       ├── androidMain/
│       ├── iosMain/
│       ├── jvmMain/
│       ├── jsMain/
│       ├── wasmJsMain/
│       └── commonTest/
├── gradle/libs.versions.toml
└── README.md
```

## Library data

The app and the catalog are deliberately separated.

| Repository | Responsibility |
| :--- | :--- |
| [Kotlib](https://github.com/Kotlib-io/Kotlib) | Multiplatform application, UI and client logic |
| [kotlib-data](https://github.com/Kotlib-io/kotlib-data) | Curated library metadata, bilingual content, assets and static API |

The data repository validates source JSON and generates a versioned static API. The application has a Ktor client configured for the following base URL:

```text
https://kotlib-io.github.io/kotlib-data/api/v1/
```

| Endpoint | Purpose |
| :--- | :--- |
| `manifest.json` | Catalog and app-update metadata |
| `catalog.json` | Searchable library summaries and categories |
| `discover.json` | Curated collections and discovery sections |
| `libraries/{id}.json` | Detailed library information, installation and examples |

For the schema, validation process, metadata conventions and content contributions, see the [API contract](https://github.com/Kotlib-io/kotlib-data/blob/main/API.md).

## Getting started

### Prerequisites

- Android Studio or IntelliJ IDEA with Kotlin Multiplatform support
- JDK 21 (the configured Gradle daemon toolchain)
- Android SDK for the configured compile SDK if building Android
- macOS and Xcode if building iOS
- Git

### Clone the project

```bash
git clone --branch develop https://github.com/Kotlib-io/Kotlib.git
cd Kotlib
```

Open the project in your IDE and let Gradle sync.

### Run locally

| Target | Command |
| :--- | :--- |
| Android debug build | `./gradlew :androidApp:assembleDebug` |
| Desktop | `./gradlew :desktopApp:run` |
| Desktop hot reload | `./gradlew :desktopApp:hotRun --auto` |
| Web — Wasm | `./gradlew :webApp:wasmJsBrowserDevelopmentRun` |
| Web — JS | `./gradlew :webApp:jsBrowserDevelopmentRun` |
| iOS | Open `iosApp/iosApp.xcodeproj` in Xcode and select a device or simulator. |

On Windows, use `gradlew.bat` in place of `./gradlew`. For Android, select a connected device or emulator in your IDE to launch the app.

### Tests

```bash
./gradlew :shared:jvmTest
./gradlew :shared:testAndroidHostTest
```

Additional configured test targets include `:shared:jsTest`, `:shared:wasmJsTest` and `:shared:iosSimulatorArm64Test` (macOS).

## Development status

The `develop` branch is the current development branch. Kotlib is at the foundation and component-building stage: the shared app entry point is still a starter screen.

**Established in the repository**

- [x] Kotlin Multiplatform project and platform entry points
- [x] Material 3 light and dark color schemes and shared typography
- [x] Initial library cards, version catalog and code-example components
- [x] Version, preview and alternative-library components
- [x] Initial Ktor HTTP client and DTO foundations
- [x] Separate catalog-data repository and API contract

**Next milestones**

- [ ] Connect the catalog API to the library list and detail screens
- [ ] Search, categories and platform filtering
- [ ] Complete English/Persian localization and RTL layouts
- [ ] Working dependency and example copy actions
- [ ] Integrate ViewModels, unidirectional state flow and navigation
- [ ] Implement local persistence and catalog synchronization
- [ ] Test the complete experience across all configured platforms
- [ ] Package and publish stable releases

## Design

The visual identity is built around Kotlib's command-symbol logo, violet and mint accents, and a developer-focused type system using Inter, JetBrains Mono and Vazirmatn.

[View the Figma concept board](https://www.figma.com/board/UJmn44uPcS4pGSslxcuKho/kotlib?node-id=0-1) · [Theme source](shared/src/commonMain/kotlin/io/github/kotlib/ui/theme)

## Contributing

Kotlib is built for developers, by developers. Contributions are welcome — whether you improve the app, document a library, translate content or report an issue.

- **Application code:** Open an [issue](https://github.com/Kotlib-io/Kotlib/issues), fork this repository, create a feature branch from `develop`, and open a pull request targeting `develop`.
- **Library metadata:** Add or improve entries in [kotlib-data](https://github.com/Kotlib-io/kotlib-data) by following its [contribution guide](https://github.com/Kotlib-io/kotlib-data/blob/main/CONTRIBUTING.md).
- **Ideas and feedback:** Share requests for new libraries, categories or improvements through GitHub issues.

## License

Kotlib is released under the [MIT License](LICENSE).

Library names, third-party logos and trademarks belong to their respective owners. Kotlib is an independent community project and is not affiliated with JetBrains, Google or the maintainers of the libraries it catalogs.

---

<div align="center">

<img src="androidApp/src/main/ic_launcher-playstore.png" width="40" height="40" alt="" />

**Discover. Understand. Build.**

Made for the Kotlin community.

[GitHub organization](https://github.com/Kotlib-io) · [Report an issue](https://github.com/Kotlib-io/Kotlib/issues/new) · [Star this project](https://github.com/Kotlib-io/Kotlib)

</div>
