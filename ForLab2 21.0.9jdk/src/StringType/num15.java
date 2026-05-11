package StringType;

import java.util.Scanner;
import java.util.Arrays;

public class num15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = in.nextLine();
        str = str.replaceAll("[\\.,\"\\-!?:;()\\[\\]']+", "");

        String strArr[] = str.split(" ");

        Arrays.sort(strArr);

        for(int i = 0; i <strArr.length; i++){
            System.out.println(strArr[i]);
        }
        
    }
}
