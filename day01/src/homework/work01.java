package homework;
//使用 if...else 编写的程序，根据数组长度对数组元素进行调整：
import java.util.Arrays;

public class work01 {
    public static void main(String[] args) {
        // 假设字符串数组array中保存若干个字符串
        String[] arr = {"罗纳尔多", "齐达内", "哈兰德"};
        System.out.println("调整前的数组元素：" + Arrays.toString(arr));

        // 请判断数组的长度
        // 如果数组的长度等于3，则进行首尾元素的位置交换
        // 如果数组的长度等于4，则进行中间元素的位置交换
        // 其余情况，不做任何处理
        if (arr.length == 3) {
            // 交换首尾元素
            String temp = arr[0];
            arr[0] = arr[arr.length - 1];
            arr[arr.length - 1] = temp;
        } else if (arr.length == 4) {
            // 交换中间元素（这里假设交换索引为1和2的元素）
            String temp = arr[1];
            arr[1] = arr[2];
            arr[2] = temp;
        }
        // 其余情况不做处理

        System.out.println("调整后的数组元素：" + Arrays.toString(arr));
    }
}