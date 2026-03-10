package pratice;
//看不懂
import java.util.Scanner;
import java.util.Random;

public class City {
    public static void main(String[] args) {
        // 定义城市数组
        String[] cities = {"北京", "上海", "广州", "深圳", "成都", "杭州", "重庆", "武汉"};

        // 创建随机数生成器和扫描器对象
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            // 随机选择一个城市（生成0到数组长度-1的随机索引）
            int index = random.nextInt(cities.length);
            String randomCity = cities[index];
            System.out.println("随机选择的城市是：" + randomCity);

            // 询问用户是否喜欢
            System.out.print("是否喜欢？(Y/N)：");
            String like = scanner.nextLine();

            // 检查用户输入，如果是Y或y则退出循环
            if (like.equalsIgnoreCase("Y")) {
                break;
            }
        }

        // 关闭扫描器
        scanner.close();
    }
}