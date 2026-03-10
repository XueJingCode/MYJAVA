package knowledge;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import apesource.util.DruidUtil;

public class Demo07DruidUtilTest {
    public static void main(String[] args) {
        System.out.println("Demo07DruidUtilTest");
        //查询account表中所有的信息
        query();
        //使用连接池进行获取连接对象，操作修改数据
        update(new Account(2, "李四", 5200));
    }

    public static void query() {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            //1.通过数据库连接池，获取连接对象
            con = DruidUtil.getConnection();
            //2.准备查询语句
            String sql = "select * from account;";
            //3.获取执行sql对象
            pst = con.prepareStatement(sql);
            //4.执行sql
            rs = pst.executeQuery();
            while (rs.next()) {
                System.out.println("id:" + rs.getInt(1) + " name:" + rs.getString(2) + " account");
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            DruidUtil.close(con, pst, rs);
        }
    }
//添加
    public static void update(Account ac) {
        Connection con = null;
        PreparedStatement pst = null;
        try {
            //1.通过数据库连接池，获取连接对象
            con = DruidUtil.getConnection();
            //2.准备查询语句
            String sql = "update account set balance = ? where id = ?;";
            //3.获取执行sql对象
            pst = con.prepareStatement(sql);
            pst.setDouble(1, ac.getBalance());
            pst.setInt(2, ac.getId());
            //4.执行sql
            int row = pst.executeUpdate();
            if (row > 0) {
                System.out.println("修改成功");
            } else {
                System.out.println("修改失败");
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            DruidUtil.close(con, pst);
        }
    }
}
