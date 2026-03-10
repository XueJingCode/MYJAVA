package JDBC;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class Demo04Login {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("进入登录界面\r\n请输入用户名");
        String nameString = sc.nextLine();
        System.out.println("请输入用户密码");
        String passworld = sc.nextLine();
        boolean b1 = login(nameString, passworld);
        if(b1) {
            System.out.println("登录成功");
        } else {
            System.out.println("登录失败");
        }
    }

    /**
     * @param userName 输入的用户名
     * @param passWorld 输入的用户密码
     * @return 返回用户登录的结果
     * @throws SQLException
     */
    private static boolean login(String userName, String passWorld) throws SQLException {
        //1.获取连接对象Connection
        Connection con = JDBCUtil.getConnection();
        //2.准备执行sql对象
        Statement stm = con.createStatement();
        //3.准备sql
        String sqlString = "SELECT * FROM USER WHERE username = '" + userName + "' AND PASSWORD = '" + passWorld + "';";
        System.out.println(sqlString);
        //4.执行sql
        ResultSet rs = stm.executeQuery(sqlString);
        return rs.next();
    }
}