package recursion;

import java.util.Scanner;

public class num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число: ");
        int number = in.nextInt();

        if (isPrime(number)) {
            System.out.println("число простое");
        } else {
            System.out.println("число составное");
        }
    }
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        return isPrime(n, 2);
    }

    private static boolean isPrime(int n, int m) {
        if (m == n) {
            return true;
        }

        if (n % m == 0) {
            return false;
        }

        return isPrime(n, m + 1);
    }
}
