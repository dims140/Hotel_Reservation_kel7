package com.hotel.reservation.dao;

import com.hotel.reservation.model.Guest;
import com.hotel.reservation.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Kelas Data Access Object (DAO) untuk entitas Guest.
 * Mengelola operasi CRUD (Create, Read, Update, Delete) untuk tamu hotel.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class GuestDAO {

    public void addGuest(Guest guest) throws SQLException {
        String sql = "INSERT INTO guests (name, id_number, phone_number, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getIdNumber());
            stmt.setString(3, guest.getPhoneNumber());
            stmt.setString(4, guest.getEmail());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    guest.setGuestId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public Guest getGuestById(int guestId) throws SQLException {
        String sql = "SELECT * FROM guests WHERE guest_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, guestId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Guest(
                            rs.getInt("guest_id"),
                            rs.getString("name"),
                            rs.getString("id_number"),
                            rs.getString("phone_number"),
                            rs.getString("email")
                    );
                }
            }
        }
        return null;
    }

    public Guest getGuestByIdNumber(String idNumber) throws SQLException {
        String sql = "SELECT * FROM guests WHERE id_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Guest(
                            rs.getInt("guest_id"),
                            rs.getString("name"),
                            rs.getString("id_number"),
                            rs.getString("phone_number"),
                            rs.getString("email")
                    );
                }
            }
        }
        return null;
    }

    public List<Guest> getAllGuests() throws SQLException {
        List<Guest> guests = new ArrayList<>();
        String sql = "SELECT * FROM guests";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                guests.add(new Guest(
                        rs.getInt("guest_id"),
                        rs.getString("name"),
                        rs.getString("id_number"),
                        rs.getString("phone_number"),
                        rs.getString("email")
                ));
            }
        }
        return guests;
    }

    public void updateGuest(Guest guest) throws SQLException {
        String sql = "UPDATE guests SET name = ?, id_number = ?, phone_number = ?, email = ? WHERE guest_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getIdNumber());
            stmt.setString(3, guest.getPhoneNumber());
            stmt.setString(4, guest.getEmail());
            stmt.setInt(5, guest.getGuestId());
            stmt.executeUpdate();
        }
    }

    public void deleteGuest(int guestId) throws SQLException {
        String sql = "DELETE FROM guests WHERE guest_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, guestId);
            stmt.executeUpdate();
        }
    }
}
