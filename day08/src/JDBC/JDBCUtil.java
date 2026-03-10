package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class JDBCUtil {
    static Connection conn = null;
    static {
        String url = "jdbc:mysql://127.0.0.1:3306/xajd?charset=utf8mb4&useSSL=false&useTimezone=true&serverTimezone=GMT%2B8";
        String username = "root";
        String password= "apesource1024";
        try {
            conn = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return conn;
    }
}
