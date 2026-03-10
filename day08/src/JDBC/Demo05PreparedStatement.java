package JDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
//防止sql注入
public class Demo05PreparedStatement {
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
        //2.准备sql// SQL语句中的参数值，使用？占位符替代参数
        String sqlString = "SELECT * FROM USER WHERE username = ? AND PASSWORD = ? ;";
        //3.准备执行sql对象
        PreparedStatement pst = con.prepareStatement(sqlString);
        //4.传入参数PreparedStatement对象：setXxx(参数1，参数2)：给指定？赋值
        pst.setString(1, userName);
        pst.setString(2, passWorld);
        //5.执行sql
        ResultSet rs = pst.executeQuery();
        return rs.next();
    }
}