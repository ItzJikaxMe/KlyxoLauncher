# Klyxo Launcher

Klyxo Launcher is an Android Minecraft: Java Edition launcher project.

## Source foundation

The complete upstream [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) source is included as the `mojo-upstream` Git submodule, pinned to upstream revision `510e12ee6825c77f6db61b8d3025841ef7b6c1e9` (branch `v3_openjdk` at import time). Its nested native/runtime submodules are retained and must also be initialized.

This preserves the upstream Android launcher application, Java/native runtime integration, rendering backends, controls, account and version-management code, installers, resources, assets, and upstream license notices. Klyxo's own UI prototype remains in `:app`; the upstream application module is `:app_mojo`.

## Clone / checkout

Use a recursive clone so all source and nested submodules are present:

```bash
git clone --recurse-submodules https://github.com/ItzJikaxMe/KlyxoLauncher.git
```

If already cloned:

```bash
git submodule update --init --recursive
```

Open the repository root in Android Studio. Use JDK 17, Gradle 8.14.5, Android SDK 36, and the NDK version required by the upstream app module.

## Build target

The original Mojo application is available as the `app_mojo` Gradle module. Its original launcher activity and UI are still upstream; the Klyxo UI has not yet been wired into the Mojo runtime. The separate `:app` module remains a Klyxo UI prototype and is not yet the full game launcher. The prototype's Launch action is intentionally informational and does not start Minecraft.

## Licensing

MojoLauncher is distributed under LGPL-3.0. Its source, notices, and license are retained in the submodule. Klyxo modifications must preserve required attribution, notices, and LGPL source/relinking obligations. Klyxo is an independent derivative project and is not an official MojoLauncher release.


## Continuous integration
A GitHub Actions workflow at `.github/workflows/android.yml` checks out the repository recursively, installs JDK 17 / Android SDK 36 / the required NDK, builds the `:app` UI prototype, and attempts both `:app_mojo:assembleFullDebug` and `:app_mojo:assembleNoruntimeDebug`. APKs are uploaded as separate workflow artifacts when the builds succeed. A successful CI run is still required to verify the native toolchain and dependency downloads.
