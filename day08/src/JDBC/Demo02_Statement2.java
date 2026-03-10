package JDBC;

import java.sql.*;

public class Demo02_Statement2 {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/xajd?charset=utf8mb4&useSSL=false&useTimezone=true&serverTimezone=GMT%2B8";//连接路径
        String username = "root";
        String password = "apesource1024";
        Connection conn = DriverManager.getConnection(url, username, password);
        System.out.println(conn);

        Statement stm = conn.createStatement();

        //String sql ="insert into account(name,balance) values('薛晶',1000)";
        String sql ="Select * from account;";

        ResultSet rs = stm.executeQuery(sql);
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int balance = rs.getInt("balance");
            System.out.println("id:"+id + " name:"+name + " balance:" + balance);
        }

        stm.close();
        conn.close();

    }
}