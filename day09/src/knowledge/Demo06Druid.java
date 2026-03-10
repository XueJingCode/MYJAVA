package knowledge;


import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

import javax.sql.DataSource;

import com.alibaba.druid.pool.DruidDataSourceFactory;

public class Demo06Druid {
    public static void main(String[] args) throws Exception {
        //设置输入流
        InputStream is = Demo06Druid.class.getResourceAsStream("/druid.properties");
        //将输入流和Properties结合起来
        Properties pl = new Properties();
        //将pl和输入流结合起来
        pl.load(is);

        //获取数据库连接池对象
        DataSource ds = DruidDataSourceFactory.createDataSource(pl);
        //通过连接池获取连接对象
        Connection conn = ds.getConnection();

        //3.获取执行sql的对象stm
        Statement stm = conn.createStatement();
        //4.定义sql进行进行表中的数据查询
        String sql = "Select * from account;";
        //5.执行sql,DQL,进行查询操作
        ResultSet rs = stm.executeQuery(sql);
        while (rs.next()) {
            //获取指定单元行中的某个单元格信息
            //参数类型: "字段名"/下标
            int id = rs.getInt("id");
            String name = rs.getString("name");
            double balance = rs.getDouble("balance");
            System.out.println("id: " + id + "name: " + name + "balance: " + balance);
        }

        conn.close();
        rs.close();
        stm.close();
    }
}