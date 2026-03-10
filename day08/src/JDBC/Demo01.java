package JDBC;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class Demo01 {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/xajd?charset=utf8mb4&useSSL=false&useTimezone=true&serverTimezone=GMT%2B8";//连接路径
        String username = "root";
        String password = "apesource1024";
        Connection conn = DriverManager.getConnection(url, username, password);
        System.out.println(conn);

        String sql ="update account set balance = 2000 where id = 1";
        Statement stm = conn.createStatement();

        int row = stm.executeUpdate(sql);
        if (row > 0) {
            System.out.println("更新成功");
        } else {
            System.out.println("更新失败");
        }

        stm.close();
        conn.close();

    }
}