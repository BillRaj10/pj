# Sales Perkasa — APK (WebView)

Aplikasi Android yang membuka https://salesperkasa.xo.je dengan layar loading berlogo Perkasa Jaya.
Kamera (absen wajah / foto kunjungan), GPS, upload file, dan tombol Back sudah didukung.

## Cara build APK (lewat GitHub)
1. Buat repository baru di GitHub, unggah SEMUA isi folder ini (termasuk folder `.github`).
2. Buka tab **Actions** → workflow **Build APK** → tunggu hijau (±5 menit).
3. Buka run tersebut → bagian **Artifacts** → unduh **SalesPerkasa-APK** → ekstrak, install `app-debug.apk` di HP.

## Pengaturan
- Ganti domain: `app/build.gradle.kts` → `APP_URL`.
- Ganti nama aplikasi: `app/src/main/res/values/strings.xml`.
- Syarat penting: domain HARUS HTTPS dengan sertifikat valid, kalau tidak kamera & GPS tidak jalan.
