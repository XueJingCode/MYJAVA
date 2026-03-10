package pratice;

public class Factorial {
    public static void main(String[] args) {
        long result = 1;
        StringBuilder expression = new StringBuilder();
        for (int i = 1; i <= 15; i++) {
            result *= i;
            if (i > 1) {
                expression.append("×");
            }
            expression.append(i);
        }
        System.out.println(expression + "=" + result);
    }
}
