# KIVI CLIENT — Fabric 1.21.11

A starter client-side mod project targeting Minecraft 1.21.11 and Java 21.

## Current prototype
- ClickGUI opened with **Right Shift**
- Five categories and clickable module toggles
- Accent theme cycling: Aqua, Purple, Red, Blue, Green
- Client-only screen; does not pause single-player

**Important:** this is the first GUI prototype. Module switches are currently visual placeholders; they do not yet implement the named gameplay/HUD features. Player overlays should be used only where allowed by the server rules.

## Build
Install JDK 21 and Gradle 9.x, then run:
- Windows: `build.bat` (or `gradle build`)
- Linux/macOS: `sh build.sh` (or `gradle build`)

The compiled mod will be in `build/libs/`.
