package com.hotel.reservation;

import com.hotel.reservation.gui.LoginFrame;

import javax.swing.*;

/**
 * Kelas utama untuk menjalankan aplikasi Sistem Reservasi Kamar Hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class Main {
    public static void main(String[] args) {
        // Pastikan GUI dijalankan di Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }
}
