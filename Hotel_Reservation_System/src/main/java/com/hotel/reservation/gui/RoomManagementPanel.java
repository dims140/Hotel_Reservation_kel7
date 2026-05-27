package com.hotel.reservation.gui;

import com.hotel.reservation.dao.RoomDAO;
import com.hotel.reservation.model.Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

/**
 * Panel GUI untuk mengelola data kamar hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class RoomManagementPanel extends JPanel {
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JTextField roomNumberField, priceField;
    private JComboBox<String> roomTypeComboBox, statusComboBox;
    private JButton addButton, updateButton, deleteButton, clearButton;

    private RoomDAO roomDAO;

    public RoomManagementPanel() {
        setLayout(new BorderLayout());
        roomDAO = new RoomDAO();
        initComponents();
        loadRooms();
        addListeners();
    }

    private void initComponents() {
        // Table Panel
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nomor Kamar", "Tipe Kamar", "Harga/Malam", "Status"}, 0);
        roomTable = new JTable(tableModel);
        add(new JScrollPane(roomTable), BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Detail Kamar"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Room Number
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Nomor Kamar:"), gbc);
        gbc.gridx = 1;
        roomNumberField = new JTextField(15);
        inputPanel.add(roomNumberField, gbc);

        // Row 1: Room Type
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Tipe Kamar:"), gbc);
        gbc.gridx = 1;
        roomTypeComboBox = new JComboBox<>(new String[]{"Regular", "VIP"});
        inputPanel.add(roomTypeComboBox, gbc);

        // Row 2: Price per Night
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Harga/Malam:"), gbc);
        gbc.gridx = 1;
        priceField = new JTextField(15);
        inputPanel.add(priceField, gbc);

        // Row 3: Status
        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        statusComboBox = new JComboBox<>(new String[]{"Available", "Occupied", "Maintenance"});
        inputPanel.add(statusComboBox, gbc);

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
                addRoom();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateRoom();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRoom();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        roomTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && roomTable.getSelectedRow() != -1) {
                displayRoomDetails();
            }
        });
    }

    private void loadRooms() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Room> rooms = roomDAO.getAllRooms();
            for (Room room : rooms) {
                tableModel.addRow(new Object[]{
                        room.getRoomId(),
                        room.getRoomNumber(),
                        room.getRoomType(),
                        room.getPricePerNight(),
                        room.getStatus()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error memuat kamar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void addRoom() {
        try {
            String roomNumber = roomNumberField.getText();
            String roomType = (String) roomTypeComboBox.getSelectedItem();
            double pricePerNight = Double.parseDouble(priceField.getText());
            String status = (String) statusComboBox.getSelectedItem();

            Room room = new Room(0, roomNumber, roomType, pricePerNight, status);
            roomDAO.addRoom(room);
            JOptionPane.showMessageDialog(this, "Kamar berhasil ditambahkan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadRooms();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga per malam harus angka yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error menambahkan kamar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateRoom() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kamar yang ingin diupdate.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int roomId = (int) tableModel.getValueAt(selectedRow, 0);
            String roomNumber = roomNumberField.getText();
            String roomType = (String) roomTypeComboBox.getSelectedItem();
            double pricePerNight = Double.parseDouble(priceField.getText());
            String status = (String) statusComboBox.getSelectedItem();

            Room room = new Room(roomId, roomNumber, roomType, pricePerNight, status);
            roomDAO.updateRoom(room);
            JOptionPane.showMessageDialog(this, "Kamar berhasil diupdate.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadRooms();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga per malam harus angka yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error mengupdate kamar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteRoom() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kamar yang ingin dihapus.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Anda yakin ingin menghapus kamar ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int roomId = (int) tableModel.getValueAt(selectedRow, 0);
                roomDAO.deleteRoom(roomId);
                JOptionPane.showMessageDialog(this, "Kamar berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                loadRooms();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error menghapus kamar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void displayRoomDetails() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow != -1) {
            roomNumberField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            roomTypeComboBox.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
            priceField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            statusComboBox.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());
        }
    }

    private void clearFields() {
        roomNumberField.setText("");
        priceField.setText("");
        roomTypeComboBox.setSelectedIndex(0);
        statusComboBox.setSelectedIndex(0);
        roomTable.clearSelection();
    }
}
