package database;

import java.sql.*;

// Poin a: implementasi class
// Poin h: implementasi JDBC
// class ini bertujuan untuk menghubungkan program java dengan database
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/badminton_db"; 
    private static final String USER = "root";
    private static final String PASSWORD = "";


    //Poin f: Penerapan exeption handling, 
    //Menambahkan driver MySQL JDBC kedalam memory, supaya java dapat berkomunikasi dg database
    static {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver not found in classpath: " +

                    e.getMessage());

        }

    }

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);

    }

    //Poin f: penerapan exception handling
    // digunakan untuk mengecek apakah koneksi ke database berhasil
    public static void checkConnection() {

        try (Connection conn = getConnection()) {

            System.out.println("Koneksi MySQL berhasil.");

        } catch (SQLException e) {

            System.out.println("Koneksi ke database gagal: " + e.getMessage());

        }

    }

}
