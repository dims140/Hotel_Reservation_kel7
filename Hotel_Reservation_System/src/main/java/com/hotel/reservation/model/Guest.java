package com.hotel.reservation.model;

/**
 * Kelas model untuk merepresentasikan entitas Tamu (Guest).
 * Anggota Kelompok:
 * - FARHAN AQIL SYAHPUTRA
 * - MUHAMMAD ADLAF HAKIM
 * - RIFKY NAOVAL
 * - ANINDIYA MAULANA DIMAS SAPUTRA
 * - DIVA AGUSTINA
 */
public class Guest {
    private int guestId;
    private String name;
    private String idNumber;
    private String phoneNumber;
    private String email;

    public Guest(int guestId, String name, String idNumber, String phoneNumber, String email) {
        this.guestId = guestId;
        this.name = name;
        this.idNumber = idNumber;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Getters and Setters
    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Guest{" +
               "guestId=" + guestId +
               ", name=\'" + name + "\'" +
               ", idNumber=\'" + idNumber + "\'" +
               ", phoneNumber=\'" + phoneNumber + "\'" +
               ", email=\'" + email + "\'" +
               "}";
    }
}
