package binArray;

import java.util.Scanner;

public class num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите N: ");
        int n = in.nextInt();

        int a[][] = craeteArray(n,n,1,18);

        System.out.println("Массив: ");
        printArray(a);

        int ans = heops(a);
        System.out.println("Сумма нижней четверти: " + ans);
    }

    static int heops(int a[][]){
        int sum = 0;

        for(int i = 0; i < a.length; i++){
            for(int j = 0 ; j < a[0].length; j++){
                if (i > j && i + j > a.length - 1) {
                    sum += a[i][j];
                }
            }
        }
        return sum;
    }
    static void printArray (int[][] a){
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.printf("%5d", a[i][j]);
            }

            System.out.println("");
        }
        System.out.println();
    }
    static int[][] craeteArray(int str,int kol,int l, int r){

        int [][] ar = new int[str][kol];

        for(int i = 0; i  < ar.length; i++){
            for(int  j = 0 ; j < ar[0].length; j++){
                ar[i][j] = (int) (Math.random() * (r - l +1)) + l;
            }
        }
        return ar;
    }
}
