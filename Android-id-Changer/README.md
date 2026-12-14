# Android id Changer

Aplikasi Android oleh **© Wavers** — package `androididchanger.app.wavers`.

## Fitur
- Tampilkan & salin Android ID (tanpa root juga bisa).
- Ganti Android ID (wajib root, Magisk / KernelSU / APatch), tombol **Acak** untuk ID random.
- **Kunci ID setelah reboot**: ID dipasang ulang otomatis lewat root setiap HP selesai menyala.
- Riwayat ID tersimpan di `Android/data/androididchanger.app.wavers/recent id/`.
- 16 bahasa (default English), pilih lewat bendera di pojok kanan atas.

## Struktur
- `app/src/main/assets/index.html` — tampilan + terjemahan.
- `app/src/main/java/androididchanger/app/wavers/MainActivity.java` — jembatan root (`su -c`), salin, simpan file.
- `app/src/main/java/androididchanger/app/wavers/BootReceiver.java` — pasang ulang ID saat HP menyala.

## Build
- **GitHub Actions**: buka tab *Actions* → *Build Android id Changer* → *Run workflow*, lalu unduh APK dari *Artifacts*.
- **Android Studio**: buka folder ini, tunggu sync, lalu *Build → Build APK(s)*.

## Perintah root
- Baca: `settings get secure android_id`
- Ganti: `settings put secure android_id <16 karakter hex>`

Catatan: di Android 8+ tiap aplikasi punya Android ID sendiri; aplikasi ini mengganti Android ID sistem.
