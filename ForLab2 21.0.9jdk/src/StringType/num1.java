package StringType;

import java.util.Scanner;

public class num1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите N: ");
        int n = in.nextInt();

        char a = 'z';

        System.out.print("z" + " ");
        while(n > 1){
            System.out.print(--a + " ");
            n--;
        }
    }
}
