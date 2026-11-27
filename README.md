# Klyxo Launcher

Klyxo Launcher is an Android (Java) project for a Minecraft: Java Edition launcher.

## Current Android app
- Landscape-first home screen with a compact left navigation rail.
- Klyxo dark/purple visual theme.
- Navigation pages for Home, Versions, Mods, Modpacks, Shaders, Skins, Controls and Settings.
- Scrollable settings screen organized into Video & Rendering, Java & Memory, Touch Controls & Input, Downloads & General, and Experimental.
- Switches, sliders, text preferences and choice dialogs persist locally with Android SharedPreferences.

## MojoLauncher feature reference
The settings categories and launcher scope are informed by the public MojoLauncher project and its documentation:
- Video renderer and resolution options.
- Java runtime, JVM arguments and memory allocation.
- Touch controls, gestures, virtual mouse, gyro and gamepad configuration.
- Download verification and download source options.
- Minecraft versions, Forge/Fabric, mods and modpack import.
- Android graphics/rendering compatibility.

Reference: https://github.com/MojoLauncher/MojoLauncher
MojoLauncher is a separate open-source project based on PojavLauncher and is licensed under LGPL-3.0. Klyxo is not an official MojoLauncher build.

## Important implementation status
This repository currently contains the Klyxo Android UI and locally saved preference controls. The following launcher engine features are **not connected yet**: Microsoft authentication, Minecraft metadata/version downloads, Java runtimes, Forge/Fabric installation, mod and modpack file management, renderer/native driver setup, and starting the Minecraft process. The section pages currently indicate where those systems will be integrated; they do not claim those operations already work.

## Build
Open the repository in Android Studio, use JDK 17, install Android SDK 35, and sync the Gradle project.
