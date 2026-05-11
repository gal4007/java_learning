package recursion;

import java.util.Scanner;

public class num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите x: ");
        int x = in.nextInt();

        System.out.print("Введите n: ");
        int n = in.nextInt();

        System.out.println("Ответ: " + power(x,n));
    }

    public static double power(double x, int n) {
        if (n == 0) {
            return 1.0;
        }

        if (n < 0) {
            return 1.0 / power(x, -n);
        }

        if (n % 2 == 0) {
            double halfPower = power(x, n / 2);
            return halfPower * halfPower;
        }
        else {
            return x * power(x, n - 1);
        }
    }
}
