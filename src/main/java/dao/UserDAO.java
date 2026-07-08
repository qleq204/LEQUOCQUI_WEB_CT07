package dao;

import context.DBContext1;
import model.User;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public UserDAO() {
    }

    // Băm mật khẩu SHA-256
    public static String hashPassword(String rawPassword) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(rawPassword.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Kiểm tra đăng nhập
    public User checkLogin(String username, String rawPassword) {

        String hashedPassword = hashPassword(rawPassword);

        // ===== DEBUG =====
        System.out.println("======================================");
        System.out.println("Username      : " + username);
        System.out.println("Raw Password  : " + rawPassword);
        System.out.println("SHA256 Hash   : " + hashedPassword);
        System.out.println("======================================");

        String sql =
                "SELECT id, username, password, email, address " +
                "FROM tbl_user " +
                "WHERE username = ? AND password = ?";

        try (
                Connection conn = new DBContext1().getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, hashedPassword);

            System.out.println("Đang thực hiện truy vấn...");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(">>> LOGIN SUCCESS <<<");

                User user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("address")
                );

                rs.close();
                return user;
            }

            rs.close();

            System.out.println(">>> LOGIN FAILED <<<");

        } catch (Exception e) {
            System.out.println(">>> DATABASE ERROR <<<");
            e.printStackTrace();
        }

        return null;
    }
}