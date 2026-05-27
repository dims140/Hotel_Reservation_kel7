# Sistem Reservasi Kamar Hotel - Java GUI & MySQL

Proyek ini adalah aplikasi desktop berbasis Java yang digunakan untuk mengelola reservasi kamar hotel. Aplikasi ini menggunakan Java Swing untuk antarmuka grafis (GUI) dan MySQL (XAMPP) sebagai basis datanya.

## Anggota Kelompok
*   FARHAN AQIL SYAHPUTRA
*   MUHAMMAD ADLAF HAKIM
*   RIFKY NAOVAL
*   ANINDIYA MAULANA DIMAS SAPUTRA
*   DIVA AGUSTINA

## Persyaratan Sistem
1.  **Java Development Kit (JDK)** versi 11 atau yang lebih baru.
2.  **XAMPP** (untuk menjalankan MySQL Server).
3.  **MySQL Connector/J** (sudah termasuk dalam konfigurasi Maven).
4.  **JCalendar** (sudah termasuk dalam konfigurasi Maven).

## Cara Menyiapkan Database
1.  Buka **XAMPP Control Panel** dan jalankan modul **Apache** dan **MySQL**.
2.  Buka browser dan akses `http://localhost/phpmyadmin`.
3.  Buat database baru dengan nama: `db_hotel_reservation`.
4.  Pilih database tersebut, lalu klik tab **Import**.
5.  Pilih file `db_hotel_reservation.sql` yang telah disediakan, lalu klik **Go** atau **Import**.

## Cara Menjalankan Aplikasi
1.  Impor proyek ini ke dalam IDE Anda (seperti NetBeans, IntelliJ IDEA, atau Eclipse).
2.  Pastikan dependensi Maven telah diunduh (MySQL Connector dan JCalendar).
3.  Jalankan kelas `com.hotel.reservation.Main`.
4.  **Data Login Default:**
    *   Username: `admin`
    *   Password: `admin123`

## Fitur Utama
*   **Manajemen Kamar:** Tambah, Update, Hapus, dan Lihat data kamar (VIP/Regular).
*   **Manajemen Tamu:** Kelola data tamu hotel.
*   **Manajemen Reservasi:** Proses reservasi kamar, hitung total harga otomatis, dan update status kamar.
*   **Login System:** Keamanan akses untuk admin/pegawai.

## Struktur Proyek
*   `src/main/java/com/hotel/reservation/Main.java`: Entry point aplikasi.
*   `com.hotel.reservation.model`: Kelas-kelas representasi data (POJO).
*   `com.hotel.reservation.dao`: Kelas-kelas untuk akses database (CRUD).
*   `com.hotel.reservation.gui`: Kelas-kelas untuk antarmuka pengguna (Swing).
*   `com.hotel.reservation.util`: Kelas utilitas (Koneksi Database).
*   `db_hotel_reservation.sql`: File SQL untuk inisialisasi database.
