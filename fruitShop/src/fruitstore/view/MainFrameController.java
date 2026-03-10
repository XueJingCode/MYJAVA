package fruitstore.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrameController extends JFrame {
    // 设置组件：顶部图片标签、底部进入系统按钮
    private JLabel tileJLabel = new JLabel(new ImageIcon("D:\\Java\\fruit.jpg"));
    private JButton btn = new JButton("进入系统");// 用户点击按钮跳转页面

    // 构造函数：初始化界面、添加组件、绑定监听器
    public MainFrameController() {
        this.init();
        this.addComponent();
        this.addListener();
    }

    // 核心修改：添加组件（将按钮固定在页面最底端）
    private void addComponent() {
        // 1. 顶部图片放在窗体的NORTH（北区），保持原有布局
        this.add(this.tileJLabel, BorderLayout.NORTH);

        // 2. 创建按钮面板：专门承载“进入系统”按钮，用于固定到底部
        JPanel btnPanel = new JPanel();
        // 面板用流式布局（FlowLayout），使按钮在面板内居中显示
        btnPanel.setLayout(new java.awt.FlowLayout());

        // 3. 调整按钮大小（优化视觉效果，可选但推荐）
        btn.setBounds(0, 0, 120, 40); // 宽120px，高40px，点击区域更友好

        // 4. 将按钮添加到面板中
        btnPanel.add(btn);

        // 5. 关键：将按钮面板放在窗体的SOUTH（南区）= 页面最底端
        this.add(btnPanel, BorderLayout.SOUTH);
    }

    // 初始化窗体基础配置
    private void init() {
        // 设置界面标题
        this.setTitle("水果超市欢迎您");
        // 窗体大小（与管理界面保持一致，视觉统一）
        this.setSize(1070, 620);
        // 窗口大小固定，不允许拉伸
        this.setResizable(false);
        // 窗体居中显示（屏幕正中央）
        this.setLocationRelativeTo(null);
        // 关闭窗体时退出程序（释放资源）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // 绑定按钮监听器：点击“进入系统”跳转管理界面
    private void addListener() {
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAdminDialog(); // 调用跳转方法
            }
        });
    }

    // 跳转至管理员管理界面（水果列表增删改查界面）
    protected void showAdminDialog() {
        new AdminDialogController(this, true).setVisible(true);
    }

    // 主方法：程序入口（可直接运行启动系统）
    public static void main(String[] args) {
        new MainFrameController().setVisible(true);
    }
}