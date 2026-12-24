# Arsitektur Nezuko SA-MP 1.0.3

Package `com.nezukosamp.game`, version 1.0.3 (103), minSdk 21, targetSdk 28, compileSdk 33. APK 35.816.002 byte, 1.137 entri.

## Launcher
- `com.nezukosamp.launcher.SplashActivity` (MAIN/LAUNCHER), `MainActivity`, `UpdateActivity`, `UpdateService`.
- Fragment server/settings/information/favorite/hosted, daftar server SAMPQuery (default 127.0.0.1:7777), favorites.
- Update: `https://raw.githubusercontent.com/Sxeldest/nzk-assets/refs/heads/main/103.json`; Discord https://discord.gg/VRV8fDdAQT; Copyright © Bondex.
- Download game files lite/full, cek file perlu diperbarui.

## Game
- `com.arizona.game.GTASA` activity landscape, UI Compose Nezuko: menu, sidebar, tab display/control/chat/voice, keyboard, scoreboard/dialog, wanted level.
- Config: `files/SAMP/nzsettings.ini`, `files/SAMP/settings.json`, `samp/settings.json`, `servers.json`, `/Android/data/com.nezukosamp.game/`; kunci chat_posx/y, chat_sizex/y, font_size, fps_limit, display_fps, modloader, monetloader, cleo_scripts, aml_scripts, monet_scripts, voice_chat, fast_connect, nick_name, samp_version 0.3.7/0.3.7-R4.
- String encryption: decryptor `r6.a.a(long)`, mixer `v4.d.X(long)`, 761/761 key terdekripsi, 301 string unik (`strings-decrypted.json`).

## Native libs (armeabi-v7a, 15)
libGTASA, libmonetloader, libcrypto_3, libsamp, libSCAnd, libAML, libImmEmulatorJ, libNezukoSA-MP, libc++_shared, libluajit-5.1, libssl_3, libBASS, libCLEO, libdobby, libshadowhook_nothing. Decompile Ghidra di `native-decompiled/`, symbols/strings di `native-analysis/`.

## Komponen & permission
13 komponen terdeklarasi (FileProvider, ProfileInstallReceiver, InitializationProvider, GTASA, Firebase measurement/discovery/init, launcher 4). Permission: INTERNET, WAKE_LOCK, storage (READ/WRITE/MANAGE_EXTERNAL_STORAGE), RECORD_AUDIO, FOREGROUND_SERVICE, REQUEST_INSTALL/DELETE_PACKAGES, BLUETOOTH, POST_NOTIFICATIONS, AD_ID, dll. Detail: `rea-package-complete.txt`.

## Batas
Hasil decompile, bukan source asli developer. Nama R8/komentar tidak pulih total; lihat MAPPING.md dan recovered-methods/REPORT.md.
