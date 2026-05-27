package com.hotel.reservation.gui;

import com.hotel.reservation.dao.GuestDAO;
import com.hotel.reservation.dao.ReservationDAO;
import com.hotel.reservation.dao.RoomDAO;
import com.hotel.reservation.model.Guest;
import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.model.Room;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

/**
 * Panel GUI untuk mengelola data reservasi kamar hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class ReservationManagementPanel extends JPanel {
    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> guestComboBox, roomComboBox, statusComboBox;
    private JDateChooser checkInDateChooser, checkOutDateChooser;
    private JTextField totalPriceField;
    private JButton addButton, updateButton, deleteButton, clearButton;

    private ReservationDAO reservationDAO;
    private GuestDAO guestDAO;
    private RoomDAO roomDAO;

    public ReservationManagementPanel() {
        setLayout(new BorderLayout());
        reservationDAO = new ReservationDAO();
        guestDAO = new GuestDAO();
        roomDAO = new RoomDAO();
        initComponents();
        loadReservations();
        addListeners();
    }

    private void initComponents() {
        // Table Panel
        tableModel = new DefaultTableModel(new Object[]{"ID Reservasi", "ID Tamu", "Nama Tamu", "ID Kamar", "Nomor Kamar", "Check-in", "Check-out", "Total Harga", "Status"}, 0);
        reservationTable = new JTable(tableModel);
        add(new JScrollPane(reservationTable), BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Detail Reservasi"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Guest
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Tamu:"), gbc);
        gbc.gridx = 1;
        guestComboBox = new JComboBox<>();
        loadGuestsIntoComboBox();
        inputPanel.add(guestComboBox, gbc);

        // Row 1: Room
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Kamar:"), gbc);
        gbc.gridx = 1;
        roomComboBox = new JComboBox<>();
        loadRoomsIntoComboBox();
        inputPanel.add(roomComboBox, gbc);

        // Row 2: Check-in Date
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Check-in:"), gbc);
        gbc.gridx = 1;
        checkInDateChooser = new JDateChooser();
        checkInDateChooser.setDateFormatString("yyyy-MM-dd");
        inputPanel.add(checkInDateChooser, gbc);

        // Row 3: Check-out Date
        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("Check-out:"), gbc);
        gbc.gridx = 1;
        checkOutDateChooser = new JDateChooser();
        checkOutDateChooser.setDateFormatString("yyyy-MM-dd");
        inputPanel.add(checkOutDateChooser, gbc);

        // Row 4: Total Price
        gbc.gridx = 0;
        gbc.gridy = 4;
        inputPanel.add(new JLabel("Total Harga:"), gbc);
        gbc.gridx = 1;
        totalPriceField = new JTextField(15);
        totalPriceField.setEditable(false); // Price will be calculated
        inputPanel.add(totalPriceField, gbc);

        // Row 5: Status
        gbc.gridx = 0;
        gbc.gridy = 5;
        inputPanel.add(new JLabel("Status Reservasi:"), gbc);
        gbc.gridx = 1;
        statusComboBox = new JComboBox<>(new String[]{"Pending", "Confirmed", "Cancelled", "Completed"});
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
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        add(inputPanel, BorderLayout.SOUTH);
    }

    private void addListeners() {
        addButton.addActionListener(e -> addReservation());
        updateButton.addActionListener(e -> updateReservation());
        deleteButton.addActionListener(e -> deleteReservation());
        clearButton.addActionListener(e -> clearFields());

        reservationTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && reservationTable.getSelectedRow() != -1) {
                displayReservationDetails();
            }
        });

        ActionListener calculatePriceListener = e -> calculateTotalPrice();
        checkInDateChooser.getDateEditor().addPropertyChangeListener(evt -> {
            if ("date".equals(evt.getPropertyName())) {
                calculatePriceListener.actionPerformed(null);
            }
        });
        checkOutDateChooser.getDateEditor().addPropertyChangeListener(evt -> {
            if ("date".equals(evt.getPropertyName())) {
                calculatePriceListener.actionPerformed(null);
            }
        });
        roomComboBox.addActionListener(calculatePriceListener);
    }

    private void loadGuestsIntoComboBox() {
        try {
            List<Guest> guests = guestDAO.getAllGuests();
            guestComboBox.removeAllItems();
            for (Guest guest : guests) {
                guestComboBox.addItem(guest.getGuestId() + " - " + guest.getName());
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error memuat tamu: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void loadRoomsIntoComboBox() {
        try {
            List<Room> rooms = roomDAO.getAllRooms(); // Load all rooms, then filter by status if needed
            roomComboBox.removeAllItems();
            for (Room room : rooms) {
                roomComboBox.addItem(room.getRoomId() + " - " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error memuat kamar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void loadReservations() {
        tableModel.setRowCount(0); // Clear existing data
        try {
            List<Reservation> reservations = reservationDAO.getAllReservations();
            for (Reservation res : reservations) {
                Guest guest = guestDAO.getGuestById(res.getGuestId());
                Room room = roomDAO.getRoomById(res.getRoomId());
                tableModel.addRow(new Object[]{
                        res.getReservationId(),
                        res.getGuestId(),
                        (guest != null ? guest.getName() : "N/A"),
                        res.getRoomId(),
                        (room != null ? room.getRoomNumber() : "N/A"),
                        res.getCheckInDate(),
                        res.getCheckOutDate(),
                        res.getTotalPrice(),
                        res.getReservationStatus()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error memuat reservasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void addReservation() {
        try {
            int guestId = Integer.parseInt(guestComboBox.getSelectedItem().toString().split(" - ")[0]);
            int roomId = Integer.parseInt(roomComboBox.getSelectedItem().toString().split(" - ")[0]);
            LocalDate checkIn = checkInDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate checkOut = checkOutDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            double totalPrice = Double.parseDouble(totalPriceField.getText());
            String status = (String) statusComboBox.getSelectedItem();

            if (checkIn.isAfter(checkOut)) {
                JOptionPane.showMessageDialog(this, "Tanggal Check-in tidak boleh setelah Tanggal Check-out.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Reservation reservation = new Reservation(0, guestId, roomId, checkIn, checkOut, totalPrice, status);
            reservationDAO.addReservation(reservation);

            // Update room status to Occupied
            Room room = roomDAO.getRoomById(roomId);
            if (room != null) {
                room.setStatus("Occupied");
                roomDAO.updateRoom(room);
            }

            JOptionPane.showMessageDialog(this, "Reservasi berhasil ditambahkan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadReservations();
            clearFields();
        } catch (NumberFormatException | NullPointerException ex) {
            JOptionPane.showMessageDialog(this, "Pastikan semua data terisi dengan benar.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error menambahkan reservasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void updateReservation() {
        int selectedRow = reservationTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih reservasi yang ingin diupdate.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int reservationId = (int) tableModel.getValueAt(selectedRow, 0);
            int guestId = Integer.parseInt(guestComboBox.getSelectedItem().toString().split(" - ")[0]);
            int roomId = Integer.parseInt(roomComboBox.getSelectedItem().toString().split(" - ")[0]);
            LocalDate checkIn = checkInDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate checkOut = checkOutDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            double totalPrice = Double.parseDouble(totalPriceField.getText());
            String status = (String) statusComboBox.getSelectedItem();

            if (checkIn.isAfter(checkOut)) {
                JOptionPane.showMessageDialog(this, "Tanggal Check-in tidak boleh setelah Tanggal Check-out.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Reservation reservation = new Reservation(reservationId, guestId, roomId, checkIn, checkOut, totalPrice, status);
            reservationDAO.updateReservation(reservation);

            // Update room status if reservation status changes to Completed or Cancelled
            if (status.equals("Completed") || status.equals("Cancelled")) {
                Room room = roomDAO.getRoomById(roomId);
                if (room != null) {
                    room.setStatus("Available");
                    roomDAO.updateRoom(room);
                }
            } else if (status.equals("Confirmed")) {
                Room room = roomDAO.getRoomById(roomId);
                if (room != null) {
                    room.setStatus("Occupied");
                    roomDAO.updateRoom(room);
                }
            }

            JOptionPane.showMessageDialog(this, "Reservasi berhasil diupdate.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadReservations();
            clearFields();
        } catch (NumberFormatException | NullPointerException ex) {
            JOptionPane.showMessageDialog(this, "Pastikan semua data terisi dengan benar.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error mengupdate reservasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void deleteReservation() {
        int selectedRow = reservationTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih reservasi yang ingin dihapus.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Anda yakin ingin menghapus reservasi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int reservationId = (int) tableModel.getValueAt(selectedRow, 0);
                int roomId = (int) tableModel.getValueAt(selectedRow, 3); // Get room_id from table

                reservationDAO.deleteReservation(reservationId);

                // Make room available again
                Room room = roomDAO.getRoomById(roomId);
                if (room != null) {
                    room.setStatus("Available");
                    roomDAO.updateRoom(room);
                }

                JOptionPane.showMessageDialog(this, "Reservasi berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                loadReservations();
                clearFields();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error menghapus reservasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void displayReservationDetails() {
        int selectedRow = reservationTable.getSelectedRow();
        if (selectedRow != -1) {
            int guestId = (int) tableModel.getValueAt(selectedRow, 1);
            String guestName = (String) tableModel.getValueAt(selectedRow, 2);
            guestComboBox.setSelectedItem(guestId + " - " + guestName);

            int roomId = (int) tableModel.getValueAt(selectedRow, 3);
            String roomNumber = (String) tableModel.getValueAt(selectedRow, 4);
            try {
                Room room = roomDAO.getRoomById(roomId);
                if (room != null) {
                    roomComboBox.setSelectedItem(roomId + " - " + roomNumber + " (" + room.getRoomType() + ")");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            checkInDateChooser.setDate(Date.from(((LocalDate) tableModel.getValueAt(selectedRow, 5)).atStartOfDay(ZoneId.systemDefault()).toInstant()));
            checkOutDateChooser.setDate(Date.from(((LocalDate) tableModel.getValueAt(selectedRow, 6)).atStartOfDay(ZoneId.systemDefault()).toInstant()));
            totalPriceField.setText(tableModel.getValueAt(selectedRow, 7).toString());
            statusComboBox.setSelectedItem(tableModel.getValueAt(selectedRow, 8).toString());
        }
    }

    private void calculateTotalPrice() {
        Date checkIn = checkInDateChooser.getDate();
        Date checkOut = checkOutDateChooser.getDate();
        String selectedRoom = (String) roomComboBox.getSelectedItem();

        if (checkIn != null && checkOut != null && selectedRoom != null) {
            try {
                int roomId = Integer.parseInt(selectedRoom.split(" - ")[0]);
                Room room = roomDAO.getRoomById(roomId);

                if (room != null) {
                    LocalDate checkInLocal = checkIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    LocalDate checkOutLocal = checkOut.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                    if (checkInLocal.isBefore(checkOutLocal)) {
                        long nights = ChronoUnit.DAYS.between(checkInLocal, checkOutLocal);
                        double price = room.getPricePerNight() * nights;
                        totalPriceField.setText(String.format("%.2f", price));
                    } else {
                        totalPriceField.setText("0.00");
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error menghitung harga: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
                totalPriceField.setText("0.00");
            } catch (NumberFormatException ex) {
                totalPriceField.setText("0.00");
            }
        } else {
            totalPriceField.setText("0.00");
        }
    }

    private void clearFields() {
        guestComboBox.setSelectedIndex(-1);
        roomComboBox.setSelectedIndex(-1);
        checkInDateChooser.setDate(null);
        checkOutDateChooser.setDate(null);
        totalPriceField.setText("");
        statusComboBox.setSelectedIndex(0);
        reservationTable.clearSelection();
    }
}
