# Nezuko v1.0.3 — bongkar total REA

APK 35816002 byte SHA-256 18be52e79d90e9318df05ea69cbbdbe4567f716d0bd6ef6afc9d92a11c9eb0a7, package com.nezukosamp.game 1.0.3(103).

Isi paket:
- sources-java-decrypted: 4197 file Java jadx, 1697 pemanggilan string terenkripsi diganti plaintext (761/761 key asli; key 0 false positive kelas lain)
- resources-jadx: 1387 file (manifest, assets, res, META-INF)
- apktool: 5724 file (AndroidManifest.xml terdecode, res, assets, smali lengkap, lib, original, unknown, apktool.yml)
- native-analysis: 45 file (symbols/headers/strings tiap .so armeabi-v7a)
- apk-inventory.json: 1137 entri APK dengan size/CRC/SHA-256 per file
- strings-decrypted.json: 301 string unik plaintext
- rea-package-complete.txt + rea-evidence-package.json: bukti REA

Endpoint: https://raw.githubusercontent.com/Sxeldest/nzk-assets/refs/heads/main/103.json ; Discord https://discord.gg/VRV8fDdAQT ; Copyright © Bondex

Batas yang tidak bisa dipulihkan dari APK: nama asli class/method hasil R8, komentar source, 91 method jadx error (smali-nya ada lengkap di apktool/smali), source C++ native .so stripped (symbols+strings+disassembly yang tersedia, bukan source asli), belum terbukti rebuild.
