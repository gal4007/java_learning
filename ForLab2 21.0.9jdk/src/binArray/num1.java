package binArray;

import java.io.*;
import java.util.Scanner;


public class num1 {
    public static void main(String[] args)throws FileNotFoundException  {
        Scanner in = new Scanner(System.in);

        //int[][] a = createArray(5,5,1,20);
        int[][] b = createArray("forNum1.txt");
        //int[][] c = createArray();

       // printArray(a);
       printArray(b);
      // printArray(c);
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

    static int[][] createArray(int str,int kol,int l, int r){

        int [][] ar = new int[str][kol];

        for(int i = 0; i  < ar.length; i++){
            for(int  j = 0 ; j < ar[0].length; j++){
                ar[i][j] = (int) (Math.random() * (r - l +1)) + l;
            }
        }
        return ar;
    }

    static int[][] createArray(){
        Scanner in = new Scanner(System.in);

        System.out.print("Введите количество строк: ");
        int str = in.nextInt();

        System.out.print("Введите количество столбцов: ");
        int kol = in.nextInt();

        int [][] ar = new int[str][kol];

        System.out.println("Вводите элементы массива: ");
        for(int i = 0; i  < ar.length; i++){
            for(int  j = 0 ; j < ar[0].length; j++){
                ar[i][j] = in.nextInt();
            }
        }
        return ar;
    }

    static int[][] createArray(String fileName) throws FileNotFoundException {
        File file = new File(fileName);

        if (file.exists()== false) {
            return null;
        }

        Scanner fileScanner = new Scanner(file);

        if (fileScanner.hasNextInt() == false) {
            fileScanner.close();
            return null;
        }
        int rows = fileScanner.nextInt();

        if (fileScanner.hasNextInt()== false) {
            fileScanner.close();
            return null;
        }
        int cols = fileScanner.nextInt();

        int[][] ar = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (fileScanner.hasNextInt()) {
                    ar[i][j] = fileScanner.nextInt();
                }
                else {
                    ar[i][j] = 0;
                }
            }
        }
        fileScanner.close();

        return ar;
    }
}
