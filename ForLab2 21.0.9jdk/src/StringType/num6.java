package StringType;

import java.util.Scanner;

public class num6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = in.nextLine();

        int answer = 0;



        for(int  i = 0; i < str.length(); i++){
            int code = (int) str.charAt(i);

            if (code > 47 && code < 58){
                answer+=code;
                answer-=48;
            }
        }

        System.out.println("Ответ: " + answer);
    }
}
