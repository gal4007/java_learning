package recursion;

import java.util.Scanner;

public class num0 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число: ");
        int number = in.nextInt();

        writeSequence(number);
    }

    public static void  writeSequence(int n){
        if(n < 0){
            System.out.println("Нужно положительное число");
            return;
        }
        if (n == 1) {
            System.out.print("1");
            return;
        }

        if (n == 2) {
            System.out.print("1 1");
            return;
        }

        int border = (n + 1) / 2;

        System.out.print(border + " ");

        writeSequence(n - 2);

        System.out.print(" " + border);
    }
}
