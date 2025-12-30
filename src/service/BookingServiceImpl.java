package service;

import database.DBConnection;
import model.Booking;
import java.sql.*;
import java.sql.Date;
import java.util.*;

//Poin b: implementasi interface bookingservice
public class BookingServiceImpl implements BookingService {
    private Scanner sc;

    public BookingServiceImpl(Scanner sc) {
        this.sc = sc;
    }

    // Poin h : penerapan JDBC yaitu fungsi create pada method tambah()
    @Override
    public void tambah() {

        // Poin f: penerapan exception handling
        try {
            System.out.println();
            System.out.println("===========================================");
            System.out.println("||           INPUT PEMBOOKINGAN          ||");
            System.out.println("===========================================");
            System.out.println("Silahkan masukkan informasi pembokingan!");
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            System.out.print("Telp: ");
            String telp = sc.nextLine();

            System.out.print("Tanggal (yyyy-mm-dd): ");
            Date tanggal = Date.valueOf(sc.nextLine());

            // Poin d: penerapan Loop untuk input lapangan sampai konfirmasi
            int lap = -1;
            while (true) {
                System.out.print("Lapangan (1/2): ");
                lap = sc.nextInt();
                sc.nextLine();

                // Poin d: penerapan percabangan untuk Validasi lapangan
                if (lap != 1 && lap != 2) {
                    System.out.println("(x) Lapangan harus 1 atau 2! Silahkan coba lagi.");
                    continue;
                }

                tampilkanJamTersedia(tanggal, lap);

                System.out.print("Apakah ingin ganti lapangan? (y/n): ");

                // Poin e: penerapan manipulasi method string mengubah string menjadi huruf kecil
                String konfirm = sc.nextLine().toLowerCase();

                // Poin d: penerapan percabangan untuk konfirmasi input y/n
                // Poin e: manipulasi method string untuk perbandingan apakah input yang
                // dimasukkan sama atau tidak
                if (konfirm.equals("n") || konfirm.equals("no")) {
                    break;
                } else if (!konfirm.equals("y") && !konfirm.equals("yes")) 
                    {
                    System.out.println("(x) Input tidak valid! Masukkan y/n.");
                    continue;
                }
            }

            // Poin d: perulangan dan percabangan jika input yang dimasukkan admin salah
            int jm = -1, js = -1;
            while (true) {
                try {
                    System.out.print("Jam mulai (7-24): ");
                    jm = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Jam selesai: ");
                    js = sc.nextInt();
                    sc.nextLine();

                    if (jm >= js || jm < 7 || js > 24) {
                        System.out.println("(x) Jam tidak valid! Jam mulai harus < jam selesai dan dalam range 7-23.");
                        continue;
                    }
                    break;
                } catch (Exception e) {
                    System.out.println("(x) Input jam harus berupa angka! Silahkan masukkan kembali.");
                    sc.nextLine();
                }
            }

            // Poin d: percabangan, mengecek apakah terjadi bentrok pada jam yang diinputkan
            if (cekBentrok(tanggal, lap, jm, js)) {
                System.out.println("(x) Jam sudah dibooking!");
                return;
            }

            // Poin d: perhitungan matematika
            double bayar = (js - jm) * 35000;
            System.out.println("Total bayar: Rp" + bayar);

            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO booking VALUES(null,?,?,?,?,?,?,?)");

            ps.setString(1, nama);
            ps.setString(2, telp);
            ps.setDate(3, tanggal);
            ps.setInt(4, lap);
            ps.setInt(5, jm);
            ps.setInt(6, js);
            ps.setDouble(7, bayar);
            ps.execute();

            Booking newBooking = new Booking(nama, telp, tanggal, lap, jm, js, bayar);
            if (newBooking.validate()) {
                System.out.println("(o) Booking berhasil!");
                newBooking.displayInfo1(); // Demo inheritance
            }

        } catch (Exception e) {
            System.out.println("Input tidak valid!");
        }
    }

    // Poin h: penerapan JDBC fungsi read pada method lihathistory()
    @Override
    public void lihatHistory() {

        // Poin f: exeption handling
        try {
            System.out.println();
            System.out.println("===========================================");
            System.out.println("||         RIWAYAT PEMBOOKINGAN          ||");
            System.out.println("===========================================");
            System.out.println("Silahkan masukkan tanggal terlebih dahulu!");
            System.out.println("------------------------------------------");
            System.out.print("Tanggal (yyyy-mm-dd): ");
            Date tgl = Date.valueOf(sc.nextLine());

            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement("SELECT * FROM booking WHERE tanggal=?");
            ps.setDate(1, tgl);

            ResultSet rs = ps.executeQuery();
            double total = 0;

            // Poin d: perulangan, percabangan, dan perhitungan matematika
            while (rs.next()) {

                // Poin a: objek Booking dari data DB (polymorphism)
                Booking booking = new Booking(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("telp"),
                        rs.getDate("tanggal"),
                        rs.getInt("lapangan"),
                        rs.getInt("jam_mulai"),
                        rs.getInt("jam_selesai"),
                        rs.getDouble("pembayaran"));

                booking.displayInfo2();

                if (!booking.validate()) {
                    System.out.println("(x) Data booking ini tidak valid!");
                }

                total += rs.getDouble("pembayaran");
            }
            System.out.println("Total pendapatan: Rp" + total);

        } catch (Exception e) {
            System.out.println("Error!");
        }
    }

    // Poin h: penerapan JDBC untuk fungsi update pada methods update()
    @Override
    public void update() {

        // Poin f: exeption handling
        try {
            System.out.println();
            System.out.println("===========================================");
            System.out.println("||          UPDATE PEMBOOKINGAN          ||");
            System.out.println("===========================================");
            System.out.println("Silahkan masukkan ID booking yang akan di update!");
            System.out.println("-------------------------------------------------");
            System.out.print("ID booking: ");
            int id = sc.nextInt();
            sc.nextLine();

            Connection c = DBConnection.getConnection();
            PreparedStatement psSelect = c.prepareStatement("SELECT * FROM booking WHERE id=?");
            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            // Poin d: percabangan
            if (!rs.next()) {
                System.out.println("(x) ID booking tidak ditemukan!");
                return;
            }

            int lapLama = rs.getInt("lapangan");
            int jmLama = rs.getInt("jam_mulai");
            int jsLama = rs.getInt("jam_selesai");
            Date tanggal = rs.getDate("tanggal");

            System.out.println("Apa yang ingin diupdate?");
            System.out.println("1. Lapangan");
            System.out.println("2. Jam mulai");
            System.out.println("3. Jam selesai");
            System.out.println("4. Semua (lapangan, jam mulai, jam selesai)");
            System.out.print("Pilih (1-4): ");
            int pilihan = sc.nextInt();
            sc.nextLine();

            int lapBaru = lapLama;
            int jmBaru = jmLama;
            int jsBaru = jsLama;

            // Poin d: percabangan dan perulangan
            // Poin e: manipulasi method string
            if (pilihan == 1 || pilihan == 4) {
                while (true) {
                    System.out.print("Lapangan baru (1/2): ");
                    lapBaru = sc.nextInt();
                    sc.nextLine();

                    if (lapBaru != 1 && lapBaru != 2) {
                        System.out.println("(x) Lapangan harus 1 atau 2!");
                        continue;
                    }

                    tampilkanJamTersedia(tanggal, lapBaru);
                    System.out.print("Apakah ingin ganti lapangan lagi? (y/n): ");
                    String konfirm = sc.nextLine().toLowerCase();
                    if (konfirm.equals("n") || konfirm.equals("no")) {
                        break;
                    }
                }
            }

            if (pilihan == 2 || pilihan == 4) {
                System.out.print("Jam mulai baru (7-23): ");
                jmBaru = sc.nextInt();
                sc.nextLine();
            }

            if (pilihan == 3 || pilihan == 4) {
                System.out.print("Jam selesai baru: ");
                jsBaru = sc.nextInt();
                sc.nextLine();
            }

            if (jmBaru >= jsBaru || jmBaru < 7 || jsBaru > 24) {
                System.out.println("(x) Jam tidak valid!");
                return;
            }

            if (cekBentrokUpdate(tanggal, lapBaru, jmBaru, jsBaru, id)) {
                System.out.println("(x) Jam sudah dibooking!");
                return;
            }

            double bayarBaru = (jsBaru - jmBaru) * 35000;

            PreparedStatement psUpdate = c.prepareStatement(
                    "UPDATE booking SET lapangan=?, jam_mulai=?, jam_selesai=?, pembayaran=? WHERE id=?");
            psUpdate.setInt(1, lapBaru);
            psUpdate.setInt(2, jmBaru);
            psUpdate.setInt(3, jsBaru);
            psUpdate.setDouble(4, bayarBaru);
            psUpdate.setInt(5, id);
            psUpdate.execute();

            System.out.println("(o) Update berhasil! Pembayaran baru: Rp" + bayarBaru);

        } catch (Exception e) {
            System.out.println("Gagal update!");
        }
    }

    private boolean cekBentrokUpdate(Date tanggal, int lapangan, int jamMulai, int jamSelesai, int excludeId) {

        // Poin f: exception handling
        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                    "SELECT * FROM booking WHERE tanggal=? AND lapangan=? AND id != ? " +
                            "AND (? < jam_selesai AND ? > jam_mulai)");
            ps.setDate(1, tanggal);
            ps.setInt(2, lapangan);
            ps.setInt(3, excludeId);
            ps.setInt(4, jamMulai);
            ps.setInt(5, jamSelesai);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            return true;
        }
    }

    // Poin h: penerapan JDBC untuk fungsi delete pada method hapus()
    @Override
    public void hapus() {

        // Poin f: exeption handling
        try {
            System.out.println();
            System.out.println("===========================================");
            System.out.println("||           HAPUS PEMBOOKINGAN          ||");
            System.out.println("===========================================");
            System.out.println("Silahkan masukkan ID booking yang akan dihapus!");
            System.out.println("-----------------------------------------------");
            System.out.print("ID booking: ");
            int id = sc.nextInt();

            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                    "DELETE FROM booking WHERE id=?");
            ps.setInt(1, id);

            ps.execute();

            System.out.println("Booking dihapus!");

        } catch (Exception e) {
            System.out.println("Gagal hapus!");
        }
    }

    private boolean cekBentrok(Date tanggal, int lapangan, int jamMulai, int jamSelesai) {

        // Poin f: exeption handling
        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                    "SELECT * FROM booking WHERE tanggal=? AND lapangan=? " +
                            "AND (? < jam_selesai AND ? > jam_mulai)");

            ps.setDate(1, tanggal);
            ps.setInt(2, lapangan);
            ps.setInt(3, jamMulai);
            ps.setInt(4, jamSelesai);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            return true;
        }
    }

    private void tampilkanJamTersedia(Date tanggal, int lapangan) {

        //Poin g: Penerapan collection framework hashset, mencegah bentrok jadwal
        Set<Integer> jamTerpakai = new HashSet<>();

        try {
            Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(
                    "SELECT jam_mulai, jam_selesai FROM booking WHERE tanggal=? AND lapangan=?");

            ps.setDate(1, tanggal);
            ps.setInt(2, lapangan);

            ResultSet rs = ps.executeQuery();

            // Simpan jam terpakai ke dalam Set
            while (rs.next()) {
                int jm = rs.getInt("jam_mulai");
                int js = rs.getInt("jam_selesai");

                for (int i = jm; i < js; i++) {
                    jamTerpakai.add(i); // Set otomatis cegah duplikat
                }
            }

            System.out.println("\nJam tersedia:");
            for (int i = 7; i < 24; i++) {
                if (!jamTerpakai.contains(i)) {
                    System.out.print(i + ".00 ");
                }
            }
            System.out.println("\n");

        } catch (Exception e) {
            System.out.println("Gagal menampilkan jam!");
        }
    }
}
