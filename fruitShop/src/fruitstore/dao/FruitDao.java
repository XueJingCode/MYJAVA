package fruitstore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import fruitstore.bean.FruitBean;
import fruitstore.tools.DruidUtil;

/**
 * 管理员数据访问类
 */
public class FruitDao {
    /**
     * 获取所有数据,将结果保存到list的集合中
     */
    public ArrayList<FruitBean> querArrayData() {
        ArrayList<FruitBean> fruitList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;//使用预处理语句进行数据库操作，防止SQL注入攻击
        ResultSet rs = null;

        try {
            conn = DruidUtil.getConnection();
            String sql = "SELECT number, fruitname, price, unit FROM fruit";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                String number = rs.getString("number");
                String fruitname = rs.getString("fruitname");
                double price = rs.getDouble("price");
                String unit = rs.getString("unit");

                FruitBean fruitBean = new FruitBean(number, fruitname, price, unit);
                fruitList.add(fruitBean);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            DruidUtil.close(conn);
        }

        return fruitList;
    }

    // 添加数据
    public void addFruitItem(FruitBean bean) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DruidUtil.getConnection();
            String sql = "INSERT INTO fruit (number, fruitname, price, unit) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, bean.getNumber());
            ps.setString(2, bean.getName());
            ps.setDouble(3, bean.getPrice());
            ps.setString(4, bean.getUnit());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            DruidUtil.close(conn);
        }
    }

    // 删除数据
    /**
     *
     * @param delNumber 用户传入编号
     * @return 根据编号进行水果信息的删除
     */
    public void delFruitItem(String delNumber) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DruidUtil.getConnection();
            String sql = "DELETE FROM fruit WHERE number = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, delNumber);

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            DruidUtil.close(conn);
        }
    }

    /**
     *
     * @param number 用户传入编号
     * @param fruitname 商品名称
     * @param price 商品价格
     * @param unit 价格单位
     * @return 根据编号进行水果信息的修改
     */
    public boolean updateFruitItem(String number, String fruitname, double price, String unit) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DruidUtil.getConnection();
            String sql = "UPDATE fruit SET fruitname = ?, price = ?, unit = ? WHERE number = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, fruitname);
            ps.setDouble(2, price);
            ps.setString(3, unit);
            ps.setString(4, number);

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            DruidUtil.close(conn);
        }
    }
}