# 0262_KasRTDigital — Aplikasi Manajemen Iuran & Kas RT Digital

**KasRT Digital** merupakan aplikasi Android berbasis **Kotlin Jetpack Compose** dengan arsitektur **MVVM** (*Model-View-ViewModel*) dan pola **Repository** yang dikembangkan untuk membantu pengurus RT dalam mengelola administrasi keuangan, data warga, jenis iuran, tagihan, serta verifikasi pembayaran secara digital. Aplikasi ini terhubung melalui REST API (Retrofit) ke layanan *backend* untuk pengolahan data operasional secara terpusat, serta dilengkapi dengan manajemen sesi dan pembaruan token otomatis menggunakan **DataStore**.

## Arsitektur Aplikasi & Layer Data

Lapisan aplikasi **KasRT Digital** dirancang dengan pemisahan tanggung jawab (*separation of concerns*) yang jelas untuk menjaga kemudahan pemeliharaan:

- **Antarmuka Pengguna (Jetpack Compose & Material 3):** Seluruh layar (`Halaman*`), komponen input, dan dialog (`Dialog*`) dibangun secara deklaratif menggunakan Kotlin Jetpack Compose dengan tema warna dan tipografi yang disesuaikan dengan identitas logo **KasRT Digital**.
- **State Management & Logika Bisnis (MVVM):** Setiap layar terhubung dengan `ViewModel` masing-masing (`AuthViewModel`, `BerandaViewModel`, `WargaViewModel`, `IuranViewModel`, `TagihanViewModel`, `VerifikasiViewModel`, `ProfilViewModel`, dll.) yang diinisialisasi melalui `PenyediaViewModel`.
- **Networking & Manajemen Sesi (Retrofit, DataStore & Coil):** Komunikasi data berformat JSON ditangani oleh Retrofit (`ServiceApiKasRT`, `ServiceApiDashboard`), autentikasi sesi disimpan secara persisten menggunakan **DataStore** (`PenyimpananSesi`) lengkap dengan pembaruan token otomatis (`PembaruToken`), serta pemuatan gambar bukti pembayaran menggunakan **Coil**.
- **Penyimpanan Lokal Bukti Pembayaran:** Mendukung unggah bukti pembayaran dari galeri maupun kamera serta penyimpanan salinan foto bukti di perangkat (`PenyimpananBukti`).

## Progres Proyek

### Pengembangan Fitur Aplikasi *(Done)*
- [x] **Autentikasi & Manajemen Sesi**
  — Registrasi akun, login, login otomatis, logout ke server, kewajiban ganti password sementara, serta pembaruan token otomatis menggunakan DataStore.
- [x] **Beranda & Ringkasan Dashboard**
  — Menampilkan menu sesuai peran pengguna (Pengurus/Bendahara & Warga) serta ringkasan informasi kas RT.
- [x] **Manajemen Data Warga**
  — Menampilkan, menambah, dan mengubah data warga RT.
- [x] **Manajemen Jenis Iuran**
  — Menambah, mengubah, menghapus, dan mencari kategori/jenis iuran RT lengkap dengan pemformatan mata uang Rupiah.
- [x] **Manajemen Tagihan**
  — Pembuatan tagihan massal oleh pengurus dan tampilan daftar tagihan bagi warga.
- [x] **Unggah Bukti & Verifikasi Pembayaran**
  — Unggah foto bukti pembayaran dari galeri/kamera, penyimpanan salinan lokal di perangkat, pencarian data pembayaran, dan verifikasi pembayaran oleh bendahara.
- [x] **Profil Pengguna**
  — Menampilkan dan mengelola informasi profil pengguna serta pembaruan kata sandi.

#### Riwayat Commit Aplikasi Android (Dec 18 – Dec 30, 2026)

| Bagian / Modul | Kode Commit |
| :--- | :--- |
| **Konfigurasi, Gradle & Manifest** | [`6382b01`](https://github.com/paw2kk/0262_KasRTDigital/commit/6382b01), [`5af63a0`](https://github.com/paw2kk/0262_KasRTDigital/commit/5af63a0), [`a1edacd`](https://github.com/paw2kk/0262_KasRTDigital/commit/a1edacd), [`f581655`](https://github.com/paw2kk/0262_KasRTDigital/commit/f581655), [`12788ad`](https://github.com/paw2kk/0262_KasRTDigital/commit/12788ad), [`221c587`](https://github.com/paw2kk/0262_KasRTDigital/commit/221c587), [`f719d45`](https://github.com/paw2kk/0262_KasRTDigital/commit/f719d45) |
| **Resources, Tema & Aset** | [`8824c4b`](https://github.com/paw2kk/0262_KasRTDigital/commit/8824c4b), [`7f3cfa1`](https://github.com/paw2kk/0262_KasRTDigital/commit/7f3cfa1), [`36ade49`](https://github.com/paw2kk/0262_KasRTDigital/commit/36ade49), [`be922ef`](https://github.com/paw2kk/0262_KasRTDigital/commit/be922ef), [`8ce4918`](https://github.com/paw2kk/0262_KasRTDigital/commit/8ce4918), [`a7d1786`](https://github.com/paw2kk/0262_KasRTDigital/commit/a7d1786), [`4518c12`](https://github.com/paw2kk/0262_KasRTDigital/commit/4518c12), [`df0b5c8`](https://github.com/paw2kk/0262_KasRTDigital/commit/df0b5c8) |
| **Data Models & Endpoint API** | [`2bcdc0d`](https://github.com/paw2kk/0262_KasRTDigital/commit/2bcdc0d), [`7935854`](https://github.com/paw2kk/0262_KasRTDigital/commit/7935854), [`ffa10d1`](https://github.com/paw2kk/0262_KasRTDigital/commit/ffa10d1), [`96f6c74`](https://github.com/paw2kk/0262_KasRTDigital/commit/96f6c74), [`adbd040`](https://github.com/paw2kk/0262_KasRTDigital/commit/adbd040), [`df2e967`](https://github.com/paw2kk/0262_KasRTDigital/commit/df2e967), [`084d27e`](https://github.com/paw2kk/0262_KasRTDigital/commit/084d27e) |
| **DataStore, Sesi & Penyimpanan** | [`a4daf09`](https://github.com/paw2kk/0262_KasRTDigital/commit/a4daf09), [`4c339f6`](https://github.com/paw2kk/0262_KasRTDigital/commit/4c339f6), [`6c684ad`](https://github.com/paw2kk/0262_KasRTDigital/commit/6c684ad), [`1ae9252`](https://github.com/paw2kk/0262_KasRTDigital/commit/1ae9252) |
| **Repositori & DI (ContainerApp)** | [`efe1178`](https://github.com/paw2kk/0262_KasRTDigital/commit/efe1178), [`b639ff9`](https://github.com/paw2kk/0262_KasRTDigital/commit/b639ff9), [`74e5d1a`](https://github.com/paw2kk/0262_KasRTDigital/commit/74e5d1a), [`5cc5952`](https://github.com/paw2kk/0262_KasRTDigital/commit/5cc5952), [`aef09e4`](https://github.com/paw2kk/0262_KasRTDigital/commit/aef09e4), [`48d3cf7`](https://github.com/paw2kk/0262_KasRTDigital/commit/48d3cf7), [`bcda376`](https://github.com/paw2kk/0262_KasRTDigital/commit/bcda376) |
| **Utils & Error Handler** | [`23103a9`](https://github.com/paw2kk/0262_KasRTDigital/commit/23103a9), [`2f630d6`](https://github.com/paw2kk/0262_KasRTDigital/commit/2f630d6), [`f9d0fc1`](https://github.com/paw2kk/0262_KasRTDigital/commit/f9d0fc1) |
| **ViewModel & State Management** | [`e7eab61`](https://github.com/paw2kk/0262_KasRTDigital/commit/e7eab61), [`1edad67`](https://github.com/paw2kk/0262_KasRTDigital/commit/1edad67), [`6906204`](https://github.com/paw2kk/0262_KasRTDigital/commit/6906204), [`200abb8`](https://github.com/paw2kk/0262_KasRTDigital/commit/200abb8), [`0b27ba9`](https://github.com/paw2kk/0262_KasRTDigital/commit/0b27ba9), [`75d9b9b`](https://github.com/paw2kk/0262_KasRTDigital/commit/75d9b9b) |
| **UI Components & Navigation** | [`ff7353d`](https://github.com/paw2kk/0262_KasRTDigital/commit/ff7353d), [`5fc406d`](https://github.com/paw2kk/0262_KasRTDigital/commit/5fc406d), [`76b1bb3`](https://github.com/paw2kk/0262_KasRTDigital/commit/76b1bb3), [`4b16126`](https://github.com/paw2kk/0262_KasRTDigital/commit/4b16126), [`2db5d9d`](https://github.com/paw2kk/0262_KasRTDigital/commit/2db5d9d) |
| **UI Screens (Halaman & Fitur)** | [`3182181`](https://github.com/paw2kk/0262_KasRTDigital/commit/3182181), [`ce6ac45`](https://github.com/paw2kk/0262_KasRTDigital/commit/ce6ac45), [`73c3005`](https://github.com/paw2kk/0262_KasRTDigital/commit/73c3005), [`9934947`](https://github.com/paw2kk/0262_KasRTDigital/commit/9934947), [`f87bca8`](https://github.com/paw2kk/0262_KasRTDigital/commit/f87bca8), [`49c9985`](https://github.com/paw2kk/0262_KasRTDigital/commit/49c9985), [`a76bb1d`](https://github.com/paw2kk/0262_KasRTDigital/commit/a76bb1d), [`4b07448`](https://github.com/paw2kk/0262_KasRTDigital/commit/4b07448), [`bf4d198`](https://github.com/paw2kk/0262_KasRTDigital/commit/bf4d198), [`95e5e89`](https://github.com/paw2kk/0262_KasRTDigital/commit/95e5e89), [`a77fa83`](https://github.com/paw2kk/0262_KasRTDigital/commit/a77fa83), [`e0c95f9`](https://github.com/paw2kk/0262_KasRTDigital/commit/e0c95f9), [`dbb7668`](https://github.com/paw2kk/0262_KasRTDigital/commit/dbb7668), [`71ff870`](https://github.com/paw2kk/0262_KasRTDigital/commit/71ff870), [`768ca0c`](https://github.com/paw2kk/0262_KasRTDigital/commit/768ca0c), [`7d8ab53`](https://github.com/paw2kk/0262_KasRTDigital/commit/7d8ab53), [`f7b05a4`](https://github.com/paw2kk/0262_KasRTDigital/commit/f7b05a4), [`ed5a953`](https://github.com/paw2kk/0262_KasRTDigital/commit/ed5a953), [`584c51f`](https://github.com/paw2kk/0262_KasRTDigital/commit/584c51f) |
| **Entry Point (Application)** | [`74b7505`](https://github.com/paw2kk/0262_KasRTDigital/commit/74b7505) |
| **Initial Commit & Docs** | [`e49b262`](https://github.com/paw2kk/0262_KasRTDigital/commit/e49b262), [`414b9d6`](https://github.com/paw2kk/0262_KasRTDigital/commit/414b9d6) |

## Fitur Utama

1. **Autentikasi & Manajemen Sesi**
   Registrasi akun, login, login otomatis, logout ke server, kewajiban ganti kata sandi sementara, dan pembaruan token otomatis.
2. **Beranda & Ringkasan Dashboard**
   Menampilkan menu navigasi sesuai peran pengguna serta ringkasan statistik/informasi kas RT.
3. **Manajemen Data Warga**
   Menampilkan daftar warga, menambah data warga baru, dan memperbarui informasi warga.
4. **Manajemen Jenis Iuran**
   Tambah, ubah, hapus, dan cari kategori/jenis iuran RT dengan format nominal Rupiah.
5. **Manajemen Tagihan**
   Pembuatan tagihan massal oleh pengurus dan daftar tagihan untuk warga.
6. **Unggah Bukti & Verifikasi Pembayaran**
   Unggah foto bukti pembayaran dari galeri maupun kamera, penyimpanan salinan lokal, pencarian transaksi, dan verifikasi pembayaran oleh bendahara.
7. **Profil Pengguna**
   Melihat dan mengelola informasi profil akun pengguna.
