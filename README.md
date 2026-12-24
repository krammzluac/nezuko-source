# Nezuko SA-MP v1.0.3 — Source Bongkar Total

Open source hasil bongkar total APK `Nezuko_v_1.0.3.apk` (35.816.002 byte, SHA-256 `18be52e79d90e9318df05ea69cbbdbe4567f716d0bd6ef6afc9d92a11c9eb0a7`), package `com.nezukosamp.game` version 1.0.3 (103), dibongkar memakai skill REA (jadx + apktool + Ghidra).

## Isi

- `sources-java-decrypted/` — 4.197 file Java hasil decompile jadx, 1.697 pemanggilan string terenkripsi diganti plaintext (761/761 key asli terdekripsi).
- `resources-jadx/` — 1.387 file resources jadx (manifest, assets, res, META-INF, lib).
- `apktool/` — 5.724 file hasil decode apktool: AndroidManifest.xml terdecode, res, assets, smali lengkap, lib, original, unknown, apktool.yml. Folder ini bisa di-rebuild jadi APK (terbukti rebuild sukses, signature debug).
- `native-decompiled/` — decompile Ghidra semua 15 lib native armeabi-v7a ke pseudocode C (libGTASA 24.951/24.954 fungsi, libmonetloader 7.376/7.382, libsamp 8.889/8.889, dll) + README-native.md.
- `native-analysis/` — 45 file symbols/headers/strings tiap `.so`.
- `apk-inventory.json` — 1.137 entri APK dengan size/CRC/SHA-256 per file.
- `strings-decrypted.json` — 301 string unik plaintext hasil dekripsi.
- `rea-package-complete.txt` + `rea-evidence-package.json` — bukti inspeksi REA.
- `README-total.md` — catatan paket bongkar.

## Temuan penting

- Endpoint update: `https://raw.githubusercontent.com/Sxeldest/nzk-assets/refs/heads/main/103.json`
- Discord: https://discord.gg/VRV8fDdAQT
- Copyright © Bondex

## Batas jujur

- Nama asli class/method hasil obfuscation R8 dan komentar source tidak bisa dipulihkan dari APK.
- 91 method jadx error decompile, tapi smali-nya lengkap di `apktool/smali`.
- Hasil Ghidra adalah pseudocode C rekonstruksi, bukan source C++ asli; nama fungsi stripped tidak pulih.
- Rebuild APK terbukti sukses terverifikasi signature, belum tentu teruji jalan di semua HP; signature debug berbeda dari asli.
