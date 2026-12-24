# Recovered methods — laporan pemulihan method error jadx

Status: **71/71 marker teridentifikasi pulih** dalam bentuk terbaca,
atas persetujuan eksplisit pengguna (2026-12-25) menjalankan jadx
alternatif dan dex2jar terhadap `Nezuko_v_1.0.3.apk`.

## Baseline

Dari `sources-java-decrypted` (4.197 file `.java`):

- `Method not decompiled`: **46**, di 37 file.
- `Code decompiled incorrectly`: **25**, di 19 file.
- Total teridentifikasi: **71**, di 55 file unik.
- README lama menyebut 91 error jadx; selisih 20 adalah error
  per-pass/kelas tanpa marker per-method (run RESTRUCTURE ulang
  melaporkan errors=109 warns=58 untuk 55 kelas ini saja, jadi angka
  error total memang tidak sama dengan jumlah method bermarker).

## Cara pemulihan dan hasil terverifikasi

1. **jadx mode SIMPLE** (`DecompilationMode.SIMPLE`, class filter 55
   kelas terdampak, `-Xss64m`): errors=6. Marker tersisa hanya
   **3** `Method not decompiled`, **0** `Code decompiled incorrectly`.
   Artinya 43/46 method gagal + 25/25 method incorrect pulih sebagai
   Java terbaca (gaya simple: lebih banyak goto/label daripada mode
   restructure). Hasil di `jadx-simple/` (55 file).
   Tiga yang masih gagal di mode ini:
   - `a2.e.c(y1.d, boolean):void`
   - `androidx.activity.b.run():void`
   - `androidx.coordinatorlayout.widget.CoordinatorLayout.p(int):void`
2. **jadx mode FALLBACK**: errors=0 warns=0, **0 marker**. Semua
   71 method terbaca sebagai pseudocode goto/label per instruksi.
   Hasil di `jadx-fallback/` (55 file).
3. **jadx mode RESTRUCTURE** dengan stack besar (`-Xss256m`): tidak
   membantu, errors=109, marker 44 not + 25 incorrect. Tidak dipakai.
4. **dex2jar v2.4 + CFR 0.152**: `classes.dex` → `nezuko.jar`,
   CFR khusus 55 kelas terdampak. Hasil di `cfr/` (55 file).
   Ketiga method sisa mode SIMPLE ada badannya di CFR:
   `a2/e.java` `c(y1.d, boolean)` baris 581,
   `androidx/activity/b.java` `run()` baris 129,
   `CoordinatorLayout.java` `p(int)` baris 959.
   Batas CFR: 42/55 file mengandung catatan
   `Unable to fully structure code`, jadi sebagian method CFR
   terstruktur tidak sempurna (label/block), walau logikanya terbaca.

## Kesimpulan jujur

- Pulih terbaca: **71/71** (jadx SIMPLE 68, sisa 3 lewat CFR;
  jadx FALLBACK mencakup semuanya sebagai pseudocode).
- Sisa gagal total: **0**.
- Ini bukan source asli developer: nama R8/komentar tidak pulih,
  mode SIMPLE/FALLBACK/CFR menghasilkan Java hasil rekonstruksi
  dengan goto/label di method kompleks, bukan kode idiomatik asli.
- File di folder ini hanya 55 kelas terdampak per alat
  (165 file `.java` total), bukan decompile ulang seluruh APK.
