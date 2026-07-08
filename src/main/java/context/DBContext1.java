package context;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext1 {

    private final String SERVER = "127.0.0.1";
    private final String PORT = "3306";
    private final String DATABASE = "appdb";
    private final String USER = "root";
    private final String PASSWORD = "Vietnam@123";

    public Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = 
                    "jdbc:mysql://" + SERVER + ":" + PORT + "/" + DATABASE
                    + "?useUnicode=true"
                    + "&characterEncoding=UTF-8"
                    + "&useSSL=false"
                    + "&serverTimezone=Asia/Ho_Chi_Minh"
                    + "&allowPublicKeyRetrieval=true";

            conn = DriverManager.getConnection(
                    url,
                    USER,
                    PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return conn;
    }

    public static void main(String[] args) {
        DBContext1 db = new DBContext1();

        if (db.getConnection() != null) {
            System.out.println("Kết nối MySQL thành công!");
        } else {
            System.out.println("Kết nối MySQL thất bại!");
        }
    }
}