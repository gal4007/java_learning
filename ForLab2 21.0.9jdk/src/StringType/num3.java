package StringType;

import java.util.Scanner;

public class num3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите строку: ");
        String str = in.nextLine();

        int answer = 0;
        for(int  i = 0; i < str.length(); i++){
            int code = (int) str.charAt(i);

            if((code > 1039 && code < 1072) || (code > 64 && code < 91) ) {
                answer++;
            }
        }

        System.out.println("Ответ: " + answer);
    }
}
