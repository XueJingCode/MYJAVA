import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import fruitstore.bean.FruitBean;
import fruitstroe.tools.DruidUtil;

/**
 * 管理员数据访问类
 */
public class FruitDao {
	/**
	 * 获取所有数据,将结果保存到list的集合中
	 */
	public ArrayList<FruitBean> queryArrayData() {
		ArrayList<FruitBean> fruitList = new ArrayList<>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// 获取数据库连接
			conn = DruidUtil.getConnection();
			// SQL语句
			String sql = "SELECT number, name, price, unit FROM fruit";
			// 创建预处理语句
			pstmt = conn.prepareStatement(sql);
			// 执行查询
			rs = pstmt.executeQuery();

			// 处理结果集
			while (rs.next()) {
				String number = rs.getString("number");
				String name = rs.getString("name");
				double price = rs.getDouble("price");
				String unit = rs.getString("unit");
				// 创建FruitBean对象并添加到集合中
				FruitBean fruitBean = new FruitBean(number, name, price, unit);
				fruitList.add(fruitBean);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 关闭资源
			DruidUtil.close(conn, pstmt, rs);
		}
		return fruitList;
	}

	// 添加数据
	public void addFruitItem(FruitBean bean) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// 获取数据库连接
			conn = DruidUtil.getConnection();
			// SQL语句
			String sql = "INSERT INTO fruit (number, name, price, unit) VALUES (?, ?, ?, ?)";
			// 创建预处理语句
			pstmt = conn.prepareStatement(sql);
			// 设置参数
			pstmt.setString(1, bean.getNumber());
			pstmt.setString(2, bean.getName());
			pstmt.setDouble(3, bean.getPrice());
			pstmt.setString(4, bean.getUnit());
			// 执行更新
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 关闭资源
			DruidUtil.close(conn, pstmt);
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
		PreparedStatement pstmt = null;

		try {
			// 获取数据库连接
			conn = DruidUtil.getConnection();
			// SQL语句
			String sql = "DELETE FROM fruit WHERE number = ?";
			// 创建预处理语句
			pstmt = conn.prepareStatement(sql);
			// 设置参数
			pstmt.setString(1, delNumber);
			// 执行更新
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 关闭资源
			DruidUtil.close(conn, pstmt);
		}
	}

	/**
	 *
	 * @param number 用户传入编号
	 * @param name 商品名称
	 * @param price 商品价格
	 * @param unit 价格单位
	 * @return 根据编号进行水果信息的修改
	 */
	public boolean updateFruitItem(String number, String name, double price, String unit) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int rowsAffected = 0;

		try {
			// 获取数据库连接
			conn = DruidUtil.getConnection();
			// SQL语句
			String sql = "UPDATE fruit SET name = ?, price = ?, unit = ? WHERE number = ?";
			// 创建预处理语句
			pstmt = conn.prepareStatement(sql);
			// 设置参数
			pstmt.setString(1, name);
			pstmt.setDouble(2, price);
			pstmt.setString(3, unit);
			pstmt.setString(4, number);
			// 执行更新
			rowsAffected = pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 关闭资源
			DruidUtil.close(conn, pstmt);
		}
		// 如果影响行数大于0，则更新成功
		return rowsAffected > 0;
	}
}