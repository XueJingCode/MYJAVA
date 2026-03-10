package JDBC;

import java.sql.*;
import java.util.Scanner;

public class Demo02_Statement3 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/xajd?charset=utf8mb4&useSSL=false&useTimezone=true&serverTimezone=GMT%2B8";
        String username1 = "root";
        String password1 = "apesource1024";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        boolean isLoginSuccess = false;

        try {
            // 1. 注册驱动（可省略，JDBC 4.0 及以上自动注册）
            // Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. 获取数据库连接
            conn = DriverManager.getConnection(url, username1, password1);
            System.out.println("数据库连接成功：" + conn);

            // 3. 创建 Statement 对象
            stmt = conn.createStatement();

            // 键盘输入用户名和密码
            Scanner scanner = new Scanner(System.in);
            System.out.print("请输入用户名：");
            String inputUsername = scanner.nextLine();
            System.out.print("请输入密码：");
            String inputPassword = scanner.nextLine();
            scanner.close();

            // 4. 执行 SQL 查询，表名改为 USER
            String sql = "SELECT * FROM USER WHERE username = '" + inputUsername + "' AND password = '" + inputPassword + "'";
            rs = stmt.executeQuery(sql);

            // 5. 处理结果集
            if (rs.next()) {
                isLoginSuccess = true;
                System.out.println("登录成功！欢迎，" + inputUsername);
            } else {
                System.out.println("登录失败！用户名或密码错误");
            }
        } catch (SQLException e) {
            System.out.println("数据库操作异常：" + e.getMessage());
        } finally {
            // 6. 释放资源
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}