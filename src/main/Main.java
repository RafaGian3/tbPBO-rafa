package main;

import aunthentifikasi.Login;
import service.*;
import java.util.Scanner;
import java.time.format.DateTimeFormatter; //Poin e: import untuk digunakan Manipulasi Method date
import java.time.LocalDateTime; //Poin e: import untuk digunakan Manipulasi Method date


public class Main {

    //Poin a: Implementasi objek scanner
    public static Scanner sc = new Scanner(System.in); 
    public static void main(String[] args) {

        System.out.println("===============================================");
        System.out.println("||  PROGRAM PEMBOOKINGAN LAPANGAN BADMINTON  ||");
        System.out.println("===============================================");
        System.out.println();
        System.out.println("Silahkan login terlebih dahulu!");
        System.out.println("-------------------------------");

        //Poin d: penerapan perulangan dan percabangan untuk memastikan login yang dilakukan valid/tidak
        while (true) {
            if (Login.login(sc)) {
                break;
            } else {
                System.out.println("(x) Username atau password tidak valid! Silahkan login kembali.");
                System.out.println();
            }
        }


        BookingService service = new BookingServiceImpl(sc); //Poin a: Pembuatan objek

        //Poin e: Manipulasi method date
        LocalDateTime sekarang= LocalDateTime.now();
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");

        //Poin d: penerapan perulangan dan percabangan untuk pemilihan menu program
        while (true) {
            System.out.println("\n"+sekarang.format(format1));
            System.out.println("--------------------------");
            System.out.println("=== MENU ===");
            System.out.println("1. Tambah Booking");
            System.out.println("2. History");
            System.out.println("3. Update Booking");
            System.out.println("4. Hapus Booking");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            int pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> service.tambah();
                case 2 -> service.lihatHistory();
                case 3 -> service.update();
                case 4 -> service.hapus();
                case 0 -> {
                    System.out.println("Keluar...");
                    System.exit(0);
                }
            }
        }
    }
}