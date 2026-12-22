# Teammate build & test steps

Requirements: Windows 10/11 64-bit, 16GB RAM, NVIDIA GTX 1060 8GB VRAM or better, 32GB free disk. (Or macOS 14+, M1 Pro or better, 16GB RAM.)

1. Install Android Studio (JDK 17 included), Android SDK platform 35/36.
2. Install PICO CLI: `npm install -g @picoxr/pico-cli && pico-cli setup`
3. Install PICO Spatial plugin + PICO Emulator (PICO OS 6) via Android Studio > Settings > Languages & Frameworks > PICO Spatial Tools.
4. Create emulator device, start it, wait for boot.
5. Clone repo, build: `./gradlew :app:assembleDebug` (Windows: `gradlew.bat`)
6. Install: `pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace`
7. Launch, screenshot: `pico-cli capture screenshot --spatial --size 1920x1080 --out shot.png`
8. Send screenshots + any crash log back. Record demo with pico-cli capture record for final video.
