package JDBC;


import java.sql.*;
import java.util.ArrayList;

public class Demo03_Statement3 {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/xajd?charset=utf8mb4&useSSL=false&useTimezone=true&serverTimezone=GMT%2B8";
        String username = "root";
        String password = "apesource1024";
        Connection conn = DriverManager.getConnection(url, username, password);
        System.out.println(conn);

        //3.获取执行sql的对象stm
        Statement stm = conn.createStatement();
        //4.定义sql进行表中的数据查询
        String sql = "Select * from account;";
        //5.执行sql,DQL,进行查询操作
        ResultSet rs = stm.executeQuery(sql);

        ArrayList<Account> list = new ArrayList<Account>();

        //循环的获取查询到的每行信息
        while(rs.next()) {
            //获取指定单元行中的某个单元格信息
            //参数类型：“字段名”/下标
            int id = rs.getInt("id");
            String name = rs.getString("name");
            double balance = rs.getDouble("balance");

            Account a1 = new Account(id, name, balance);
            list.add(a1);
        }

        System.out.println(list);

        stm.close();
        conn.close();
    }
}