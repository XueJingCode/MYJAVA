package fruitstore.view;

import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import fruitstore.bean.FruitBean;
import fruitstore.service.AdminService;


//此类为超市货架窗口管理类
public  class AdminDialogController extends JDialog {
    // 定义服务类，使用完整功能服务
    private AdminService adminService = new AdminService();
    // 定义界面使用到的组件作为成员变量
    private JLabel tableJLabel = new JLabel("水果列表");// 水果列表标题
    private JScrollPane tablePane = new JScrollPane(); // 创建一个滚动窗口
    protected JTable  table = new JTable();// 水果列表
    private JLabel numberJLabel = new JLabel("水果编号");
    private JLabel nameJLabel = new JLabel("水果名称");
    private JLabel priceJLabel = new JLabel("水果单价");
    private JLabel unitJLabel = new JLabel("计价单位");

    // 添加功能组件
    protected JTextField addNumberText = new JTextField(6);// 添加编号文本框
    protected JTextField addNameText = new JTextField(6);// 添加名称文本框
    protected JTextField addPriceText = new JTextField(6);// 添加单价文本框
    protected JTextField addUnitText = new JTextField(6);// 添加计价单位文本框
    private JButton addBtn = new JButton("添加水果");// 添加编号文本框

    // 修改功能组件
    protected JTextField updateNumberText = new JTextField(6);// 修改编号文本框
    protected JTextField updateNameText = new JTextField(6);// 修改名称文本框
    protected JTextField updatePriceText = new JTextField(6);// 修改单价文本框
    protected JTextField updateUnitText = new JTextField(6);// 修改单位文本框
    private JButton updateBtn = new JButton("修改水果");// 修改按钮

    // 删除功能组件
    protected JTextField delNumberText = new JTextField(6);// 添加编号文本框进行删除
    private JButton delBtn = new JButton("删除水果");// 删除按钮

    // 构造方法
    public AdminDialogController() {
        this(null, true);
    }

    public AdminDialogController(Frame owner, boolean model) {
        super(owner, model);
        this.init();// 进行初始化操作
        this.addComponent();// 添加组件
        this.addListener();// 添加监听器
        // 创建对象时展示数据
        queryFruitItem();
    }

    // 添加监听器
    private void addListener() {
        // 添加按钮监听器
        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addFruitItem();
            }
        });

        // 修改按钮监听器
        updateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateFruitItem(); //调用修改方法
            }
        });

        // 删除按钮监听器
        delBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 按下删除按钮，进行删除操作
                delFruitItem();
            }
        });
    }


    protected void delFruitItem() {
        // 获取数据
        try {
            // 获取要删除的数据
            String delNumber = delNumberText.getText();
            // 调用adminService的删除服务
            boolean delSucess = adminService.delFruitItem(delNumber);
            // 如果删除成功
            if (delSucess) {
                // 添加后刷新表格
                queryFruitItem();
                //删除成功后，文本框中的内容清空
                delNumberText.setText("");
            } else {
                // 没有添加成功弹窗错误提示
                JOptionPane.showMessageDialog(this, "没有这个编号的水果，请检查数据");
            }
        }catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "注意传入参数");
        }

    }

    protected void updateFruitItem() {
        // 获取数据
        try {
            // 获取数据
            String addNumber = updateNumberText.getText();
            String addName = updateNameText.getText();
            String addPrice =  updatePriceText.getText();
            String addUnit =  updateUnitText.getText();
            // 调用adminService的添加服务
            boolean addSucess = adminService.updateFruitItem(addNumber, addName, addPrice, addUnit);
            // 如果添加成功
            if (addSucess) {
                // 修改后刷新表格
                queryFruitItem();
                //修改成功，文本框中内容清空
                updateNumberText.setText("");
                updateNameText.setText("");
                updatePriceText.setText("");
                updateUnitText.setText("");
            } else {
                // 没有添加成功弹窗错误提示
                JOptionPane.showMessageDialog(this, "水果编号不能重复,请检查数据");
            }
        }catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "注意传入参数");
        }

    }


    protected void addFruitItem() {
        try {
            // 获取数据
            String addNumber = addNumberText.getText();
            String addName = addNameText.getText();
            String addPrice = addPriceText.getText();
            String addUnit = addUnitText.getText();
            // 调用adminService的添加服务
            boolean addSucess = adminService.addFruitItem(addNumber, addName, addPrice, addUnit);
            // 如果添加成功
            if (addSucess) {
                // 添加后刷新表格
                queryFruitItem();

                //添加成功，文本框中内容清空
                addNumberText.setText("");
                addNameText.setText("");
                addPriceText.setText("");
                addUnitText.setText("");
            } else {
                // 没有添加成功弹窗错误提示
                JOptionPane.showMessageDialog(this, "水果编号不能重复,请检查数据");
            }
        }catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "注意传入参数");
        }

    }


    protected void queryFruitItem() {
        String[] thread = { "水果编号", "水果名称", "水果单价(/元)", "计价单位" };
        ArrayList<FruitBean> dataArrayList = adminService.queryFruitItem();
        String[][] tbody = list2Array(dataArrayList);
        // 将查询到的结果为table赋值
        TableModel model = new DefaultTableModel(tbody, thread);
        table.setModel(model);
    }

    // 集合数据转为二维数组方法
    public String[][] list2Array(ArrayList<FruitBean> list) {
        // 根据FruitBean的model与集合数据定义JTable的数据二维数组
        String[][] tbody = new String[list.size()][4];
        for (int i = 0; i < list.size(); i++) {
            FruitBean fruitBean = list.get(i);
            tbody[i][0] = fruitBean.getNumber();
            tbody[i][1] = fruitBean.getName();
            tbody[i][2] = fruitBean.getPrice() + "";
            tbody[i][3] = fruitBean.getUnit();
        }
        return tbody;
    }


    // 添加组件
    private void addComponent() {
        // 取消布局
        this.setLayout(null);
        // 表格标题
        tableJLabel.setBounds(500, 20, 70, 25);
        this.add(tableJLabel);

        // 表格
        table.getTableHeader().setReorderingAllowed(false);// 列不能移动
        table.getTableHeader().setResizingAllowed(false);// 不可拉动表格
        table.setEnabled(false);// 不可更改数据
        tablePane.setBounds(50, 50, 1000, 300);
        tablePane.setViewportView(table);
        this.add(tablePane);

        // 字段标题
        numberJLabel.setBounds(50, 250, 70, 25);
        nameJLabel.setBounds(150, 250, 70, 25);
        priceJLabel.setBounds(250, 250, 70, 25);
        unitJLabel.setBounds(350, 250, 70, 25);
        this.add(numberJLabel);
        this.add(nameJLabel);
        this.add(priceJLabel);
        this.add(unitJLabel);

        // 添加组件
        addNumberText.setBounds(50, 380, 80, 25);
        addNameText.setBounds(150, 380, 80, 25);
        addPriceText.setBounds(250, 380, 80, 25);
        addUnitText.setBounds(350, 380, 80, 25);
        this.add(addNumberText);
        this.add(addNameText);
        this.add(addPriceText);
        this.add(addUnitText);
        addBtn.setBounds(460, 380, 90, 25);
        this.add(addBtn);

        // 修改组件
        updateNumberText.setBounds(50, 420, 80, 25);
        updateNameText.setBounds(150, 420, 80, 25);
        updatePriceText.setBounds(250, 420, 80, 25);
        updateUnitText.setBounds(350, 420, 80, 25);
        this.add(updateNumberText);
        this.add(updateNameText);
        this.add(updatePriceText);
        this.add(updateUnitText);
        updateBtn.setBounds(460, 420, 90, 25);
        this.add(updateBtn);

        // 删除组件
        delNumberText.setBounds(50, 460, 80, 25);
        this.add(delNumberText);
        delBtn.setBounds(460, 460, 90, 25);
        this.add(delBtn);
    }

    // 进行初始化操作
    private void init() {
        this.setTitle("水果超市欢迎您");
        this.setSize(1070,640);// 窗体大小和位置
        this.setLocationRelativeTo(null);//设定在窗口的中心
        this.setResizable(false); // 窗体大小固定
    }

}
