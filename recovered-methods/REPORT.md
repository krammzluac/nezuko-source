# Recovered methods — laporan sementara (terblokir persetujuan eksekusi)

Status: **belum ada method yang dipulihkan (0)**. Pekerjaan decompile ulang
belum dijalankan karena hasil penjelajahan workspace memicu pemeriksaan
execution-risk: memproses APK dan menjalankan jar decompiler yang ada di
workspace dapat menjalankan kode dari konten tersebut. Diperlukan persetujuan
eksplisit pengguna untuk melanjutkan dengan menjalankan jadx
(`jadx-headless-mcp-0.8.0-all.jar`) terhadap `Nezuko_v_1.0.3.apk`, dan bila
perlu mengunduh/menjalankan dex2jar + CFR/Fernflower di workspace.

## Angka baseline terverifikasi dari teks hasil lama

Dihitung langsung dari `~/workspace/nezuko-apk/decompiled/sources`
(4.197 file `.java`), dan cocok dengan hitungan di
`~/workspace/nezuko-source-repo/sources-java-decrypted`:

- `Method not decompiled`: **46** kemunculan, 46 signature unik, di 37 file.
- `Code decompiled incorrectly`: **25** kemunculan, di 19 file.
- Baris `JADX ERROR`: **52**, di 39 file. Rinciannya:
  - `JadxOverflowException in pass: RegionMakerVisitor`: 35
  - `StackOverflowError in pass: RegionMakerVisitor`: 5
  - `JadxRuntimeException in pass: ConstructorVisitor`: 4
  - `Method code generation error`: 2
  - `Method generation error`: 2
  - `JadxRuntimeException in pass: IfRegionVisitor`: 2
  - `JadxRuntimeException in pass: RegionMakerVisitor`: 1
  - `Type inference failed`: 1

Catatan kejujuran angka: README repo menyebut **91 method jadx error**,
tetapi marker yang bisa diidentifikasi per-method di source hanya
46 + 25 = **71**. Selisih 20 belum bisa dijelaskan dari teks source saja;
kemungkinan angka 91 adalah hitungan error total yang dilaporkan jadx saat
run lama (termasuk error per-pass/kelas yang tidak meninggalkan marker
per-method), tetapi itu belum terverifikasi dan tidak diklaim di sini.

## Sisa gagal dan sebab

- Pulih: **0**.
- Sisa: seluruhnya — 46 method tidak terdecompile sama sekali dan
  25 method terdecompile tidak benar menurut marker jadx di atas
  (total teridentifikasi 71; klaim lama 91, selisih 20 belum terverifikasi).
- Sebab belum dipulihkan: menunggu persetujuan eksplisit pengguna untuk
  menjalankan decompiler terhadap APK seperti dijelaskan di atas.
  Sebab kegagalan jadx lama yang terbaca dari marker: dominan overflow
  `RegionMakerVisitor` (35 + 5 stack overflow), sisanya error
  ConstructorVisitor/IfRegionVisitor/code generation/type inference.

## Langkah berikut sesudah persetujuan

1. Jalankan jadx dengan opsi alternatif (fallback/simple mode,
   showInconsistentCode, --deobf bila relevan) ke folder terpisah.
2. Bila masih gagal, coba dex2jar + CFR/Fernflower di workspace.
3. Bandingkan per-method terhadap 71 marker teridentifikasi di atas,
   salin hanya method yang benar-benar pulih ke folder ini, dan perbarui
   laporan ini dengan angka pulih/sisa yang terverifikasi.
