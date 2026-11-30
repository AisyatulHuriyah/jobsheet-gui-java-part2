package backend_perpus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class MemberController {

    public static boolean add(Member m) {
        String sql = "INSERT INTO member (name, address, no_hp, jenis_member) VALUES(?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error added: " + e.getMessage());
            return false;
        }
    }

    // READ ALL
    public static ArrayList<Member> getAll() {
        ArrayList<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member";
        try (Connection conn = KoneksiDB.getConnection(); 
             Statement st = conn.createStatement(); 
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("no_hp"),
                    rs.getString("jenis_member")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error displayed: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Member m) {
        String sql = "UPDATE member SET name=?, address=?, no_hp=?, jenis_member=? WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.setInt(5, m.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error update: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM member WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error delete: " + e.getMessage());
            return false;
        }
    }
}