# 0262_KasRTDigital

**KasRT Digital** adalah aplikasi Android berbasis **Kotlin** dan **Jetpack Compose** yang dirancang untuk membantu pengurus RT dalam mengelola administrasi keuangan dan data warga secara digital. Aplikasi ini menggunakan arsitektur **MVVM** (Model-View-ViewModel) dengan pola **Repository** serta terintegrasi dengan API backend untuk manajemen data dan autentikasi.

## ✨ Fitur Utama

Berdasarkan struktur kode dan antarmuka aplikasi, fitur-fitur utama yang tersedia meliputi:

* **Autentikasi & Manajemen Sesi**
  * Registrasi dan Login pengguna (`HalamanLogin`, `HalamanRegister`).
  * Penyimpanan sesi dan pembaruan token otomatis (`PenyimpananSesi`, `PembaruToken`).
* **Beranda & Ringkasan Dashboard**
  * Menampilkan ringkasan informasi keuangan/kas RT secara cepat (`HalamanBeranda`, `RingkasanDashboard`).
* **Manajemen Data Warga**
  * Mengelola daftar dan informasi warga (`HalamanWarga`, `DialogWarga`).
* **Manajemen Jenis Iuran**
  * Menambah, melihat, dan mengelola kategori/jenis iuran RT (`HalamanIuran`, `DialogIuran`).
* **Manajemen Tagihan**
  * Melihat daftar tagihan dan membuat tagihan baru untuk warga (`HalamanTagihan`, `HalamanBuatTagihan`).
* **Verifikasi & Bukti Pembayaran**
  * Verifikasi pembayaran iuran yang masuk beserta tampilan bukti pembayaran (`HalamanVerifikasi`, `DialogBukti`, `PenyimpananBukti`).
* **Profil Pengguna**
  * Menampilkan dan mengelola informasi profil pengurus/pengguna (`HalamanProfil`).
* **Utilitas**
  * Pemformatan mata uang otomatis ke format Rupiah (`FormatRupiah`).

## 🏗️ Arsitektur & Struktur Proyek

Proyek ini menerapkan arsitektur **MVVM (Model-View-ViewModel)** dengan pemisahan layer yang jelas:

```text
app/src/main/java/com/example/a0262_kasrtdigital/
├── model/          # Data class, API Service (ServiceApiKasRT, ServiceApiDashboard), manajemen sesi & token
├── repositori/     # Implementasi pola Repository & Dependency Injection (ContainerApp)
├── ui/theme/       # Konfigurasi tema Jetpack Compose (Color, Theme, Type)
├── uicontroller/   # Definisi rute & peta navigasi (PetaNavigasi, Destinasi*)
├── util/           # Fungsi bantu/utilitas (FormatRupiah)
├── view/           # Komponen UI / layar aplikasi (Halaman*, Dialog*, komponen input)
├── viewmodel/      # Logika bisnis & state management untuk setiap halaman
├── AplikasiKasRT.kt
└── MainActivity.kt
```

## 🛠️ Teknologi yang Digunakan

* **Bahasa Pemrograman:** Kotlin (2.0.0)
* **UI Toolkit:** Jetpack Compose (Material 3)
* **Arsitektur:** MVVM + Repository Pattern
* **Navigasi:** Compose Navigation (`PetaNavigasi`)
* **Build System:** Gradle (Kotlin DSL & Version Catalog `libs.versions.toml`)
* **Networking:** REST API Client (`ServiceApiKasRT`, `ServiceApiDashboard`)

## 📅 Progres Pengembangan (Commit History)

Berikut adalah riwayat progres pengembangan aplikasi secara kronologis beserta kode *commit*-nya:

### 30 Desember 2026
* **Commit `414b9d6`** : membuat file README.md

### 25 Desember 2026
* **Commit `df0b5c8`** : tambah ikon menu
* **Commit `584c51f`** : perbarui halaman register dan tambah layar konfirmasi
* **Commit `ed5a953`** : perbarui halaman register dan tambah layar konfirmasi
* **Commit `f7b05a4`** : perbarui tampilan halaman login
* **Commit `4518c12`** : tambah logo aplikasi
* **Commit `a7d1786`** : sesuaikan tema warna dengan logo

### 24 Desember 2026
* **Commit `8ce4918`** : tambah aset drawable logo kasrt dan logo kasrt teks
* **Commit `7d8ab53`** : tambah pencarian pada verifikasi pembayaran
* **Commit `f719d45`** : naikkan Kotlin ke 2.5.0 agar kompatibel dengan Coil
* **Commit `1ae9252`** : login otomatis dan logout ke server
* **Commit `6c684ad`** : tambah pembaruan token otomatis
* **Commit `df2e967`** : tambah data ringkasan dashboard
* **Commit `084d27e`** : tambah data ringkasan dashboard
* **Commit `768ca0c`** : verifikasi pembayaran oleh bendahara
* **Commit `bcda376`** : tambah data dan repositori verifikasi
* **Commit `71ff870`** : unggah bukti pembayaran dari galeri dan kamera
* **Commit `48d3cf7`** : tambah unggah dan hapus bukti di repositori
* **Commit `4c339f6`** : simpan salinan foto bukti di perangkat

### 23 Desember 2026
* **Commit `dbb7668`** : tagihan massal dan daftar tagihan warga
* **Commit `aef09e4`** : tambah data dan repositori tagihan
* **Commit `e0c95f9`** : wajibkan ganti password sementara
* **Commit `a77fa83`** : buat halaman profil
* **Commit `adbd040`** : tambah data dan endpoint profil
* **Commit `95e5e89`** : tambah dan ubah data warga
* **Commit `2db5d9d`** : hubungkan menu data warga
* **Commit `bf4d198`** : buat halaman data warga
* **Commit `75d9b9b`** : tambah WargaViewModel
* **Commit `5cc5952`** : tambah repositori warga
* **Commit `96f6c74`** : tambah model dan endpoint warga
* **Commit `4b07448`** : tambah, ubah, dan hapus jenis iuran
* **Commit `a76bb1d`** : tambah operasi ubah data jenis iuran
* **Commit `4b16126`** : hubungkan beranda ke jenis iuran
* **Commit `49c9985`** : buat halaman daftar jenis iuran
* **Commit `f9d0fc1`** : tambah format rupiah
* **Commit `0b27ba9`** : tambah IuranViewModel dengan pencarian
* **Commit `74e5d1a`** : tambah repositori iuran
* **Commit `ffa10d1`** : tambah model dan endpoint jenis iuran
* **Commit `f87bca8`** : buat beranda sesuai peran
* **Commit `9934947`** : buat beranda sesuai peran
* **Commit `200abb8`** : tambah BerandaViewModel
* **Commit `2f630d6`** : pisahkan pembaca pesan error
* **Commit `76b1bb3`** : hubungkan login dan register
* **Commit `5fc406d`** : tambah destinasi navigasi
* **Commit `73c3005`** : buat halaman register
* **Commit `ff7353d`** : tambah komponen input
* **Commit `6906204`** : tambah RegisterViewModel
* **Commit `23103a9`** : pisahkan pembaca pesan error
* **Commit `be922ef`** : tambah teks register
* **Commit `ce6ac45`** : tampilkan halaman login
* **Commit `3182181`** : buat halaman login
* **Commit `1edad67`** : tambah factory ViewModel
* **Commit `e7eab61`** : tambah AuthViewModel untuk login
* **Commit `36ade49`** : tambah teks halaman login
* **Commit `221c587`** : daftarkan AplikasiKasRT di manifest
* **Commit `74b7505`** : tambah kelas Application
* **Commit `b639ff9`** : konfigurasi Retrofit dan container aplikasi
* **Commit `efe1178`** : tambah repositori autentikasi
* **Commit `a4daf09`** : simpan sesi login dengan DataStore
* **Commit `12788ad`** : Enable cleartext traffic in AndroidManifest
* **Commit `f581655`** : minta izin jaringan lokal saat aplikasi dibuka
* **Commit `a1edacd`** : tambah izin internet
* **Commit `7935854`** : tambah endpoint login dan register
* **Commit `2bcdc0d`** : tambah model data autentikasi
* **Commit `7f3cfa1`** : atur tema warna dan tipografi
* **Commit `8824c4b`** : tambah struktur package, dimens, dan string
* **Commit `5af63a0`** : tambah dependensi navigation, retrofit, datastore, dan coil
* **Commit `6382b01`** : Fix package declaration syntax in MainActivity and update project settings

### 18 Desember 2026
* **Commit `e49b262`** : Initial commit

## 🚀 Cara Menjalankan Proyek

1. **Clone repositori ini:**
   ```bash
   git clone https://github.com/paw2kk/0262_KasRTDigital.git
   ```
2. **Buka di Android Studio:**
   * Buka Android Studio.
   * Pilih **Open** dan arahkan ke folder `0262_KasRTDigital`.
3. **Sinkronisasi Gradle:**
   * Tunggu hingga Android Studio selesai melakukan sinkronisasi dependensi dari `build.gradle.kts` dan `gradle/libs.versions.toml`.
4. **Konfigurasi Endpoint API (Jika Diperlukan):**
   * Sesuaikan alamat server/base URL backend pada `ContainerApp.kt` atau file konfigurasi API terkait agar terhubung dengan server Anda.
5. **Jalankan Aplikasi:**
   * Hubungkan perangkat Android fisik atau jalankan Emulator.
   * Klik tombol **Run (▶)** di Android Studio.

## 📄 Lisensi

Proyek ini dibuat untuk keperluan pembelajaran dan pengembangan aplikasi **KasRT Digital**. Silakan sesuaikan lisensi sesuai kebutuhan repositori Anda.
