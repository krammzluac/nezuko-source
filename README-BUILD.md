# Build

## Terbukti: apktool
`apktool b apktool -o Nezuko-rebuilt-unsigned.apk` lalu zipalign + sign (uber-apk-signer). Terbukti sukses, signature v1/v2/v3 debug terverifikasi, 1.137 entri, 15 lib identik. Signature debug berbeda dari asli: uninstall versi asli dulu. Belum terbukti install/jalan di HP pemilik.

## Skeleton Gradle
`settings.gradle`, `build.gradle`, `app/build.gradle` adalah kerangka project menunjuk source/resources/assets/lib hasil bongkar. Belum terbukti build Gradle penuh: dependensi AndroidX/Compose/Firebase ter-obfuscate R8 dan 71-91 method jadx bermasalah, jadi jangan klaim buildable penuh dari Gradle.
