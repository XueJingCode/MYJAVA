package fruitstore.dao;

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
	public ArrayList<FruitBean> querArrayData() {
		return null;
		
	}

	// 添加数据
	public void addFruitItem(FruitBean bean) {
		
	}

	// 删除数据
	/**
	 * 
	 * @param delNumber 用户传入编号
	 * @return 根据编号进行水果信息的删除
	 */
	public void delFruitItem(String delNumber) {
		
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
		return  false;
	}
}
