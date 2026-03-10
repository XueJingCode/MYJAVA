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
	// 设置组件
	private JLabel tileJLabel = new JLabel(new ImageIcon("D:\\图片\\fruit.jpg"));
	private JButton btn = new JButton("进入系统");// 用户点击按钮进行页面的跳转

	// 构造函数
	public MainFrameController(){
			this.init();
			this.addComponent();
			this.addListener();
		}

	// 添加组件
	private void addComponent() {
		// 窗体使用默认的边界布局，北区放入图片
		this.add(this.tileJLabel, BorderLayout.NORTH);
		// 创建JPanel对象
		JPanel btnPanel = new JPanel();
		// 清除布局
		btnPanel.setLayout(null);
		// 将JPanel添加到窗体中
		this.add(btnPanel);
		// 定义边界位置,表示设置按钮的
		btn.setBounds(0, 0, 1070, 50);
		// 将按钮添加组件中
		btnPanel.add(btn);
	}

	private void init() {
		// 设置界面的标题
		this.setTitle("水果超市欢迎您");
		// 窗体大小与位置
		this.setSize(1070, 620);
		// 窗口大小固定
		this.setResizable(false);
		// GUITools.center(this); //设置窗口在屏幕上的位置
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	// 添加监听器
	private void addListener() {
		btn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				showAdminDialog();
			}
		});
	}

	//展示用户登录对话框界面
	protected void showAdminDialog() {
		new AdminDialogController(this, true).setVisible(true);
	}

}
