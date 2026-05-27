package com.hotel.reservation.gui;

import javax.swing.*;
import java.awt.*;
import com.hotel.reservation.gui.RoomManagementPanel;
import com.hotel.reservation.gui.GuestManagementPanel;
import com.hotel.reservation.gui.ReservationManagementPanel;

/**
 * Kelas GUI untuk dashboard utama sistem reservasi hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Sistem Reservasi Kamar Hotel - Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Panel untuk Manajemen Kamar
        RoomManagementPanel roomPanel = new RoomManagementPanel();
        tabbedPane.addTab("Kamar", roomPanel);

        // Panel untuk Manajemen Tamu
        GuestManagementPanel guestPanel = new GuestManagementPanel();
        tabbedPane.addTab("Tamu", guestPanel);

        // Panel untuk Manajemen Reservasi
        ReservationManagementPanel reservationPanel = new ReservationManagementPanel();
        tabbedPane.addTab("Reservasi", reservationPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainDashboard().setVisible(true);
        });
    }
}
