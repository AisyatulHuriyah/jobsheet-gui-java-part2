package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberController {

    public static boolean saveMember(MemberGym member) {
        try {
            Connection conn = TestKoneksi.getConnection();
            if (conn == null) {
                System.out.println("Connection null! Can't save.");
                return false;
            }

            // Perhatikan: kolom database kita pakai (nama, usia, paket)
            String sql = "INSERT INTO member_gym (nama, usia, paket) VALUES(?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, member.getName());
            stmt.setInt(2, member.getAge());
            stmt.setString(3, member.getPackageType());

            stmt.executeUpdate();
            stmt.close();
            conn.close();
            
            return true;
            
        } catch (Exception e) {
            System.out.println("Failed to save: " + e.getMessage());
            return false;
        }
    }
}