package model;

import java.sql.Date;

//Poin c: penerapan pewarisan, yaitu pembuatan subclass booking dari superclass person
public class Booking extends Person {
    public int id, lapangan, jamMulai, jamSelesai;
    public Date tanggal;
    public double pembayaran;

    // Poin a: penerapan construktor
    public Booking(int id, String nama, String telp, Date tanggal, int lapangan,
            int jamMulai, int jamSelesai, double pembayaran) {
        super(nama, telp);
        this.id = id;
        this.tanggal = tanggal;
        this.lapangan = lapangan;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.pembayaran = pembayaran;
    }

    public Booking(String nama, String telp, Date tanggal, int lapangan,
            int jamMulai, int jamSelesai, double pembayaran) {
        super(nama, telp);
        this.tanggal = tanggal;
        this.lapangan = lapangan;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.pembayaran = pembayaran;
    }

    @Override
    public void displayInfo1() {
        System.out.println("Booking Info: " + getNama() + " | Telp: " + getTelp() +
                " | Lapangan: " + lapangan + " | Jam: " + jamMulai + "-" + jamSelesai +
                " | Pembayaran: Rp" + pembayaran);
    }

     @Override
    public void displayInfo2() {
        System.out.println("Booking Info: " + id+ " | "+ getNama() + " | Telp: " + getTelp() +
                " | Lapangan: " + lapangan + " | Jam: " + jamMulai + "-" + jamSelesai +
                " | Pembayaran: Rp" + pembayaran);
    }


    // Poin d: penerapan percabangan
    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        return jamMulai < jamSelesai && jamMulai >= 7 && jamSelesai <= 24 && 
        (lapangan == 1 || lapangan == 2);
    }
}
