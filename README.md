<div align="center">
  <img alt="project's banner" src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/design/ic_banner2.png" width="1080" />

  <h1>NextVisualizer</h1>
  <p>
    NextVisualizer is an audio visualizer library extracted from the
    <a href="https://github.com/N-Zik-Group/N-Zik">N-Zik</a> project. It provides various
    visual effects and painters (FFT bars, waves, particles, etc.) that can be rendered
    dynamically on a canvas to visualize audio sessions.
  </p>
  <p>
    <strong>Note:</strong> This project is a fork of the Next Visualizer implementation
    originally created by <a href="https://github.com/jeffshee/NextGenVisualizer">jeffshee</a>.
  </p>
</div>

<br>

<div align="center">
  
  <p align="center">
    <a href="build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/nextvisualizer-min.svg" alt="Minimum Android version and API for this library" /></a>
    <a href="build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/nextvisualizer-compile.svg" alt="Android SDK used to compile this library" /></a>
    <a href="build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/nextvisualizer-max.svg" alt="Declared maximum Android API for this library" /></a>
    <a href="build.gradle.kts"><img src="https://raw.githubusercontent.com/N-Zik-Group/N-Zik/main/assets/stats/badges/nextvisualizer-stack.svg" alt="Library development stack" /></a>
  </p>

  [![License: Apache 2.0](https://img.shields.io/github/license/N-Zik-Group/Next-Visualizer?style=flat&color=blue)](https://www.apache.org/licenses/LICENSE-2.0)
  [![CodeFactor](https://img.shields.io/codefactor/grade/github/N-Zik-Group/Next-Visualizer?style=flat&label=CodeFactor)](https://www.codefactor.io/repository/github/n-zik-group/next-visualizer)
[![GitHub Code Quality](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/github-code-quality/codeql/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/github-code-quality/codeql)
  
</div>

<div align="center">

## 📚 Wiki

[![Ask DeepWiki](https://img.shields.io/badge/Ask-DeepWiki-8d5cff?style=flat)](https://deepwiki.com/N-Zik-Group/Next-Visualizer)

<br>

## 🌍 Community

Join the N-Zik Discord:

<a href="https://discord.gg/bneHC7QRje">
  <img src="https://discord.com/api/guilds/1345079801324634193/widget.png?style=banner2" alt="Discord Server">
</a>

<br>

</div>

# 🎧 Features

- **FFT Painters**: Analog, Bar, Circle Bar, Line, Polygon, Wave, etc.
- **Modifiers**: Beat, Blend, Compose, Glitch, Move, Rotate, Scale, Shake, Zoom.
- **Miscellaneous**: Background, Gradient, SimpleText, Icon rendering.

# 📜 Integration

Update existing imports to use the `app.n_zik.android.nextvisualizer` namespace.

N-Zik includes this library as `:nextvisualizer`. When adding it to a different Android app, register the checkout in the host's `settings.gradle.kts`. Adjust the directory if your checkout lives elsewhere.

```kotlin
include(":nextvisualizer")
project(":nextvisualizer").projectDir = file("modules/nextvisualizer")
```

In the app's `build.gradle.kts`, add the project dependency.

```kotlin
dependencies {
    implementation(project(":nextvisualizer"))
}
```

The host build supplies plugin versions and the `libs` catalog. Compare its aliases with [the library catalog](gradle/libs.versions.toml) and [module build file](build.gradle.kts) before syncing. The module build file defines the Java target, compile SDK and minimum Android API.

## Verify the integration

Run the first command from the standalone library checkout or the second from the N-Zik root. On Windows, replace `./gradlew` with `gradlew.bat`.

```sh
# Standalone
./gradlew assembleDebug

# N-Zik
./gradlew :nextvisualizer:assembleDebug
```

The build should produce a debug AAR under `build/outputs/aar/`. To check rendering, connect [VisualizerView](src/main/kotlin/app/n_zik/android/nextvisualizer/views/VisualizerView.kt) to a helper and painter with `setup` in the host app. Play a local test tone, switch presets, then leave and reopen the screen. Confirm that the drawing responds to audio again.

# 📁 Structure

The source files are placed under `src/main/kotlin/app/n_zik/android/nextvisualizer/` grouped by their feature
(`audio`, `options`, `painters`, `presets`, `render`, `views`). Import the helper and snapshot from `audio` and image, text and background painters from `painters.layers`.

# ⚙️ Requirements

- See the [standalone build](build.gradle.kts) for the minimum Android API and the compile SDK.
- Apache Commons Math3
- Timber (for logging)

# 🤝 Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for setup, verification and pull requests.

# 👀 Status

[![N-Zik Roadmap](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/mobile-roadmap.yml/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/mobile-roadmap.yml)

[![Roadmap Reconciliation](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/roadmap-reconcile.yml/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/roadmap-reconcile.yml)

[N-Zik roadmap](https://github.com/orgs/N-Zik-Group/projects/1)

[![Refresh contributor grids](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/readme-contributors.yml/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/readme-contributors.yml)

[![Automatic Dependency Submission](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/dependency-graph/auto-submission/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/dependency-graph/auto-submission)  
[![CodeQL](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/codeql.yml/badge.svg)](https://github.com/N-Zik-Group/Next-Visualizer/actions/workflows/codeql.yml)

# 👥 Contributors

<!-- project-contributors:start -->
<p align="center">
<a href="https://github.com/NEVARLeVrai"><img src="https://avatars.githubusercontent.com/u/63956787?v=4" width="54" height="54" alt="NEVARLeVrai" title="NEVARLeVrai" /></a>
</p>
<!-- project-contributors:end -->

# 🎖️ Credits

See the [N-Zik credits](https://github.com/N-Zik-Group/N-Zik/blob/main/ComposeN-Zik/src/androidMain/res/raw/credits.md#android-extension-modules).

Made with ❤️ by the N-Zik Group community · Licensed under Apache 2.0 - see [LICENSE](LICENSE)
