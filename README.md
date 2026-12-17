# WargaHub P06

Aplikasi Android untuk membantu warga mencatat dan mengelola laporan permasalahan lingkungan secara terstruktur.

## Deskripsi Proyek

WargaHub merupakan proyek praktikum Android yang dikembangkan menggunakan Kotlin dan Jetpack Compose. Aplikasi ini menerapkan autentikasi, otorisasi berdasarkan peran pengguna, penyimpanan data lokal, serta pengelolaan izin notifikasi.

Aplikasi ini merupakan simulasi praktikum lokal dan belum terhubung dengan sistem kelurahan atau layanan pemerintahan.

## Fitur Aplikasi

- Halaman Welcome dan Login.
- Autentikasi akun demo.
- Hak akses berdasarkan peran Warga dan Petugas.
- Membuat laporan permasalahan lingkungan.
- Melihat detail laporan.
- Mengubah dan menghapus laporan sesuai hak akses.
- Pencarian dan filter laporan.
- Petugas dapat mengubah status laporan.
- Penyimpanan laporan secara lokal.
- Pengaturan tema aplikasi.
- Pengaturan izin dan pengujian notifikasi.
- Halaman informasi privasi aplikasi.

## Teknologi yang Digunakan

- Kotlin
- Android Studio
- Jetpack Compose
- Material Design 3
- ViewModel
- Repository Pattern
- Room Database
- DataStore / Preferences
- Android Notification System

## Akun Demo

Gunakan akun berikut untuk pengujian aplikasi:

| Peran | Email | Password |
|---|---|---|
| Warga | nadia@demo.local | Warga#062026 |
| Warga | raka@demo.local | Warga#062026 |
| Petugas | petugas@demo.local | Warga#062026 |

Catatan: Akun di atas hanya digunakan untuk simulasi praktikum.

## Cara Menjalankan Proyek

1. Clone atau unduh repository ini.
2. Buka folder proyek melalui Android Studio.
3. Tunggu proses Gradle Sync selesai.
4. Hubungkan perangkat Android atau jalankan emulator.
5. Tekan tombol Run untuk menjalankan aplikasi.

## Pengujian

Pengujian aplikasi meliputi:

- Login menggunakan akun Warga dan Petugas.
- Pemisahan data laporan antarwarga.
- Tambah, lihat, ubah, dan hapus laporan sesuai hak akses.
- Pencarian dan filter laporan.
- Perubahan status laporan oleh Petugas.
- Pengujian izin notifikasi.
- Pengujian penyimpanan data lokal.

## Status Proyek

Proyek ini dibuat untuk memenuhi kegiatan Praktikum Mobile Programming P06.

**Nama Proyek:** WargaHub P06  
**Platform:** Android  
**Status:** Pengembangan dan pengujian praktikum.