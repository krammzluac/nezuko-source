# renamed-source — Pemulihan nama R8 + komentar rekonstruksi

Salinan source Nezuko dengan nama class obfuscated diganti nama hasil pemulihan
berbasis bukti (string/signature/konteks dari `../MAPPING.md`), plus komentar
header bertanda `[reconstructed]` di tiap file.

## Angka

- File disalin: 299 (124 `com.nezukosamp` + class terpetakan yang file-nya ada)
- Class terpetakan di rename-mapping.json: 182 (Tinggi 145, Sedang 33, Rendah 4)
- Referensi fully-qualified ditulis ulang: 11894
- Deklarasi class diganti nama: 179
- Rename method/field kurasi berbasis bukti: 40 penerapan
  (SettingsHelper addFavoriteServer/getIntSetting/putFloatSetting/isNetworkConnected dll,
  StringDecryptor.decryptString, mixer decryptor)
- Komentar rekonstruksi ditambah: 299 file

## Batas jujur

- Nama dan komentar ASLI persis developer tidak tersimpan di APK: R8 membuangnya
  saat build, komentar memang tidak masuk bytecode sama sekali. Yang dipulihkan
  di sini adalah nama rekonstruksi berbasis bukti, bukan nama asli.
- Class synthetic bucket hasil merging R8 tidak pernah punya satu nama asli.
- Rename hanya diterapkan pada referensi fully-qualified/import dan deklarasi;
  pemanggilan simple-name satu huruf di file lain tidak diganti membabi buta
  karena rawan tabrakan nama. Salinan ini untuk dibaca, bukan dijamin compile.
