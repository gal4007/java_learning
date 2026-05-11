package binArray;

import java.util.Scanner;

public class num4 {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);

        System.out.println("Введите N: ");
        int  n = in.nextInt();

        System.out.println("Введите M: ");
        int  m = in.nextInt();

        int ar[][] = new int[n][m];

        int number = 1;

        for (int i = 0; i < m; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < n; j++) {
                    ar[j][i] = number;

                    number++;
                }
            } else {
                for (int j = n - 1; j >= 0; j--) {
                    ar[j][i] = number;

                    number++;
                }
            }
        }
     printArray(ar);
    }

    static void printArray (int[][] a){
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.printf("%5d", a[i][j]);
            }
            // перевод строки после вывода очередной строчки
            System.out.println("");
        }
        System.out.println();
    }
}
