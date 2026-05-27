# Rancangan Sistem Reservasi Kamar Hotel

## 1. Arsitektur Sistem

Sistem ini akan dibangun menggunakan arsitektur 3-tier sederhana:

1.  **Presentation Layer (GUI):** Dibangun dengan Java Swing, menyediakan antarmuka pengguna untuk interaksi dengan sistem.
2.  **Business Logic Layer:** Berisi kelas-kelas model (POJO) dan kelas-kelas DAO (Data Access Object) yang menangani logika bisnis dan interaksi dengan database.
3.  **Data Access Layer:** Menggunakan JDBC untuk terhubung ke database MySQL.

## 2. Struktur Database (MySQL)

Database akan diberi nama `db_hotel_reservation`.

### Tabel: `rooms`
Untuk menyimpan informasi kamar hotel.

| Kolom           | Tipe Data      | Keterangan                               |
| :-------------- | :------------- | :--------------------------------------- |
| `room_id`       | INT(11)        | Primary Key, Auto Increment              |
| `room_number`   | VARCHAR(10)    | Nomor kamar, harus unik                  |
| `room_type`     | ENUM('VIP', 'Regular') | Tipe kamar (VIP atau Regular)           |
| `price_per_night` | DECIMAL(10, 2) | Harga per malam                          |
| `status`        | ENUM('Available', 'Occupied', 'Maintenance') | Status ketersediaan kamar                |

### Tabel: `guests`
Untuk menyimpan informasi tamu.

| Kolom           | Tipe Data      | Keterangan                               |
| :-------------- | :------------- | :--------------------------------------- |\n| `guest_id`      | INT(11)        | Primary Key, Auto Increment              |
| `name`          | VARCHAR(100)   | Nama lengkap tamu                        |
| `id_number`     | VARCHAR(50)    | Nomor identitas tamu (KTP/Paspor), unik  |
| `phone_number`  | VARCHAR(20)    | Nomor telepon tamu                       |
| `email`         | VARCHAR(100)   | Alamat email tamu                        |

### Tabel: `reservations`
Untuk menyimpan informasi reservasi kamar.

| Kolom               | Tipe Data      | Keterangan                               |
| :------------------ | :------------- | :--------------------------------------- |
| `reservation_id`    | INT(11)        | Primary Key, Auto Increment              |
| `guest_id`          | INT(11)        | Foreign Key ke `guests.guest_id`         |
| `room_id`           | INT(11)        | Foreign Key ke `rooms.room_id`           |
| `check_in_date`     | DATE           | Tanggal check-in                         |
| `check_out_date`    | DATE           | Tanggal check-out                        |
| `total_price`       | DECIMAL(10, 2) | Total harga reservasi                    |
| `reservation_status`| ENUM('Pending', 'Confirmed', 'Cancelled', 'Completed') | Status reservasi                         |

### Tabel: `users`
Untuk menyimpan informasi pengguna (admin/pegawai) yang dapat login ke sistem.

| Kolom       | Tipe Data      | Keterangan                               |
| :---------- | :------------- | :--------------------------------------- |
| `user_id`   | INT(11)        | Primary Key, Auto Increment              |
| `username`  | VARCHAR(50)    | Username untuk login, unik               |
| `password`  | VARCHAR(255)   | Password pengguna (disarankan di-hash)   |
| `role`      | ENUM('Admin', 'Employee') | Peran pengguna (Admin atau Employee)     |

## 3. Implementasi OOP dalam Java

*   **Encapsulation:** Semua atribut kelas model akan `private` dengan metode `public` getter dan setter.
*   **Inheritance:** Kelas `User` dapat menjadi kelas dasar, dengan `Admin` dan `Employee` sebagai kelas turunan, atau menggunakan `role` enum untuk membedakan peran.
*   **Polymorphism:** Akan diterapkan melalui interface atau abstract class untuk operasi CRUD pada DAO, memungkinkan implementasi yang berbeda untuk berbagai entitas.
*   **Abstraction:** Interface atau abstract class akan digunakan untuk mendefinisikan kontrak operasi database (CRUD) yang akan diimplementasikan oleh kelas-kelas DAO.

## 4. Penanganan Error (Exception Handling)

Sistem akan menggunakan `try-catch` block untuk menangani potensi error seperti koneksi database gagal, input yang tidak valid, atau operasi file yang bermasalah, sehingga aplikasi tetap stabil dan memberikan umpan balik yang informatif kepada pengguna.
