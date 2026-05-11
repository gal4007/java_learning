package recursion;

import java.util.Scanner;

public class num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число: ");
        int number = in.nextInt();

        System.out.println("Ответ: " + digitalRoot(number));
    }

    public static int digitalRoot(long n) {
        if (n < 10){
            return (int) n;
        }

        return digitalRoot(sumDigits(n));
    }
    private static long sumDigits(long n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumDigits(n / 10);
    }
}
