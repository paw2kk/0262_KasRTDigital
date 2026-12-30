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

```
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

Berikut adalah riwayat progres pengembangan aplikasi berdasarkan catatan commit di repositori:

### 29 Desember 2026
* Tambah ikon menu
* Perbarui halaman register dan tambah layar konfirmasi
* Perbarui tampilan halaman login
* Tambah logo aplikasi
* Sesuaikan tema warna dengan logo

### 26 Desember 2026
* Tambah aset drawable logo kasrt dan logo kasrt teks
* Tambah pencarian pada verifikasi pembayaran
* Pastikan Kotlin ke 2.0.0 agar kompatibel dengan Coil
* Login otomatis dan logout ke server
* Tambah pembaruan token otomatis
* Tambah data ringkasan dashboard
* Verifikasi pembayaran oleh bendahara
* Tambah data dan repositori verifikasi
* Unggah bukti pembayaran dari galeri dan kamera
* Tambah unggah dan hapus bukti di repositori
* Simpan salinan foto bukti di perangkat

### 23 Desember 2026
* Tagihan manual dan daftar tagihan warga
* Tambah data dan repositori tagihan
* Wajibkan ganti password sementara
* Buat halaman profil
* Tambah data dan endpoint profil
* Tambah dan ubah data warga
* Hubungkan menu data warga
* Buat halaman data warga
* Tambah `WargaViewModel`
* Tambah repositori warga
* Tambah model dan endpoint warga
* Tambah, ubah, dan hapus jenis iuran
* Tambah operasi ubah data jenis iuran
* Hubungkan beranda ke jenis iuran
* Buat halaman daftar jenis iuran
* Tambah format rupiah
* Tambah `IuranViewModel` dengan pencarian

## 🚀 Cara Menjalankan Proyek

1. **Clone repositori ini:**

   ```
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

Proyek ini dibuat untuk keperluan pembelajaran dan pengembangan aplikasi **KasRT Digital**. Silakan sesuaikan lisensi sesuai kebutuhan repositori Anda.
