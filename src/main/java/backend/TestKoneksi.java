package backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestKoneksi {

    public static void main(String[] args) {
        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("Koneksi BERHASIL!");
        } else {
            System.out.println("Koneksi GAGAL!");
        }
    }

    public static Connection getConnection() {
        // Port pakai 3307 dan password root123 (sesuai Docker kamu)
        String url = "jdbc:mysql://localhost:3307/db_gym?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
        String user = "root";
        String pass = "root123";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}