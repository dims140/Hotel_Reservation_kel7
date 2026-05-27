package com.hotel.reservation.gui;

import com.hotel.reservation.dao.GuestDAO;
import com.hotel.reservation.model.Guest;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

/**
 * Panel GUI untuk mengelola data tamu hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class GuestManagementPanel extends JPanel {
    private JTable guestTable;
    private DefaultTableModel tableModel;
    private JTextField nameField, idNumberField, phoneField, emailField;
    private JButton addButton, updateButton, deleteButton, clearButton;

    private GuestDAO guestDAO;

    public GuestManagementPanel() {
        setLayout(new BorderLayout());
        guestDAO = new GuestDAO();
        initComponents();
        loadGuests();
        addListeners();
    }

    private void initComponents() {
        // Table Panel
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nama", "No. Identitas", "Telepon", "Email"}, 0);
        guestTable = new JTable(tableModel);
        add(new JScrollPane(guestTable), BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Detail Tamu"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Nama:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        inputPanel.add(nameField, gbc);

        // Row 1: ID Number
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("No. Identitas:"), gbc);
        gbc.gridx = 1;
        idNumberField = new JTextField(20);
        inputPanel.add(idNumberField, gbc);

        // Row 2: Phone Number
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Telepon:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        inputPanel.add(phoneField, gbc);

        // Row 3: Email
        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        inputPanel.add(emailField, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        addButton = new JButton("Tambah");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Hapus");
        clearButton = new JButton("Bersihkan");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        add(inputPanel, BorderLayout.SOUTH);
    }

    private void addListeners() {
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addGuest();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGuest();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteGuest();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        guestTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && guestTable.getSelectedRow() != -1) {
                displayGuestDetails();
            }
        });
    }

    private void loadGuests() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Guest> guests = guestDAO.getAllGuests();
            for (Guest guest : guests) {
                tableModel.addRow(new Object[]{
                        guest.getGuestId(),
                        guest.getName(),
                        guest.getIdNumber(),
                        guest.getPhoneNumber(),
                        guest.getEmail()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error memuat tamu: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void addGuest() {
        try {
            String name = nameField.getText();
            String idNumber = idNumberField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || idNumber.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama, No. Identitas, dan Telepon tidak boleh kosong.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Guest guest = new Guest(0, name, idNumber, phone, email);
            guestDAO.addGuest(guest);
            JOptionPane.showMessageDialog(this, "Tamu berhasil ditambahkan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadGuests();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error menambahkan tamu: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateGuest() {
        int selectedRow = guestTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tamu yang ingin diupdate.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int guestId = (int) tableModel.getValueAt(selectedRow, 0);
            String name = nameField.getText();
            String idNumber = idNumberField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || idNumber.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama, No. Identitas, dan Telepon tidak boleh kosong.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Guest guest = new Guest(guestId, name, idNumber, phone, email);
            guestDAO.updateGuest(guest);
            JOptionPane.showMessageDialog(this, "Tamu berhasil diupdate.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadGuests();
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error mengupdate tamu: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteGuest() {
        int selectedRow = guestTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih tamu yang ingin dihapus.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Anda yakin ingin menghapus tamu ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int guestId = (int) tableModel.getValueAt(selectedRow, 0);
                guestDAO.deleteGuest(guestId);
                JOptionPane.showMessageDialog(this, "Tamu berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                loadGuests();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error menghapus tamu: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void displayGuestDetails() {
        int selectedRow = guestTable.getSelectedRow();
        if (selectedRow != -1) {
            nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            idNumberField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            phoneField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            emailField.setText(tableModel.getValueAt(selectedRow, 4) != null ? tableModel.getValueAt(selectedRow, 4).toString() : "");
        }
    }

    private void clearFields() {
        nameField.setText("");
        idNumberField.setText("");
        phoneField.setText("");
        emailField.setText("");
        guestTable.clearSelection();
    }
}
