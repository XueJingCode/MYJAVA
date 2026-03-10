package fruitstore.service;

import java.util.ArrayList;

import fruitstore.bean.FruitBean;
import fruitstore.dao.FruitDao;

/**
 * 管理员服务类
 */
public class AdminService {
    private FruitDao adminDao = new FruitDao();

    // 查询服务
    public ArrayList<FruitBean> queryFruitItem() {
        // 调用Dao层的获取所有数据
        ArrayList<FruitBean> data = adminDao.querArrayData();
        // 返回数据
        return data;
    }

    // 添加服务
    public boolean addFruitItem(String number, String name, String price, String unit) {
        // 调用Dao层获取所有数据方法获取所有数据
        ArrayList<FruitBean> data = queryFruitItem();
        // 使用输入的编号与所有数据对比
        for (int i = 0; i < data.size(); i++) {
            FruitBean fruitBean = data.get(i);
            // 如果存在重复编号的数据，则添加元素不成功
            if (number.equals(fruitBean.getNumber())) {
                return false;
            }
        }
        // 如果没有重复编号，将数据封装成FruitBean对象
        FruitBean thisFruitBean = new FruitBean(number, name, Double.parseDouble(price), unit);
        // 调用Dao层的添加数据方法
        adminDao.addFruitItem(thisFruitBean);
        // 在添加数据后，返回添加成功
        return true;
    }

    // 修改服务
    public boolean updateFruitItem(String number, String name, String price, String unit) {
        System.out.println(number + " "+name+" "+price+" "+unit);
        double priceNumber = Double.parseDouble(price);
        System.out.println(priceNumber);
        boolean result = adminDao.updateFruitItem( number, name, priceNumber,  unit);
        return result;
    }

    // 删除服务
    public boolean delFruitItem(String delNumber) {
        // 调用Dao层获取所有数据方法获取所有数据
        ArrayList<FruitBean> data = queryFruitItem();
        // 使用输入的编号与所有数据对比
        for (int i = 0; i < data.size(); i++) {
            FruitBean fruitBean = data.get(i);
            // 如果存在重复编号的数据，则添加元素不成功
            if (delNumber.equals(fruitBean.getNumber())) {
                //调用Dao层的删除指定编号数据方法
                adminDao.delFruitItem(delNumber);
                //在删除数据后，返回添加成功
                return true;
            }
        }
        //如果不存在相同编号数据，则不可以删除
        return false;
    }

}
