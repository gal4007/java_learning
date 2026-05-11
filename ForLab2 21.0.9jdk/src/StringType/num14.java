package StringType;

import java.util.Scanner;

public class num14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите строку: ");
        String str = in.nextLine();

        System.out.println("Ответ: " + smallLen(str));
    }

    public static int smallLen(String str){

        if(str.length() == 0){
            return 0;
        }
        //.,!?:;-()[]\"'
        int answer =2147483647; //можно максимально записать в тип String
        int cnt = 0;


        str = str.replaceAll("[\\.,\"\\-!?:;()\\[\\]']+", " ");

        str = str + " ";
        for(int i = 0; i < str.length(); i++){
            char ch = (char) str.charAt(i);

            //.,!?:;-()[]\"'"
            if(!Character.isWhitespace(ch)){
                cnt++;
            }
            else{
                if (cnt < answer){
                    answer = cnt;
                }
                cnt = 0;
            }
        }
        return answer;
    }
}
