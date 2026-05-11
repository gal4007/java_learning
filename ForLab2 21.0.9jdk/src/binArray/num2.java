package binArray;

import java.util.Scanner;

public class num2 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Введите N: ");
        int n = in.nextInt();

        System.out.print("Введите M: ");
        int m = in.nextInt();

        int a[][] = craeteArray(m, n, -100, 100);

        System.out.println("Массив: ");
        printArray(a);

        //найдем макс элемент
        int mx = a[0][0];

        for(int i = 0 ; i < m; i++){
            for(int  j = 0; j < n; j++){
                if(a[i][j] > mx){
                    mx = a[i][j];
                }
            }
        }
        System.out.println("Максимальнй элемент: " + mx);
        //найдем и выведем индексы

        System.out.println("Индексы: ");
        for(int  i = 0; i < m; i++){
            for(int  j = 0; j< n; j++){
                if(a[i][j] == mx){
                    System.out.println(i +" " + j);
                }
            }
        }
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
