package com.hotel.reservation.model;

import java.time.LocalDate;

/**
 * Kelas model untuk merepresentasikan entitas Reservasi.
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class Reservation {
    private int reservationId;
    private int guestId;
    private int roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;
    private String reservationStatus;

    public Reservation(int reservationId, int guestId, int roomId, LocalDate checkInDate, LocalDate checkOutDate, double totalPrice, String reservationStatus) {
        this.reservationId = reservationId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.reservationStatus = reservationStatus;
    }

    // Getters and Setters
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    @Override
    public String toString() {
        return "Reservation{" +
               "reservationId=" + reservationId +
               ", guestId=" + guestId +
               ", roomId=" + roomId +
               ", checkInDate=" + checkInDate +
               ", checkOutDate=" + checkOutDate +
               ", totalPrice=" + totalPrice +
               ", reservationStatus=\'" + reservationStatus + "\\'" +
               "}";
    }
}
