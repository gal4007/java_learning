package StringType;

import java.util.Scanner;

public class num13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = in.nextLine();

        System.out.println("Ответ: " + colA(str));
    }
    public static int colA(String str){
        int answer = 0;

        int cnt = 0;
        for(int i = 0; i < str.length(); i++){

            char ch = (char) str.charAt(i);

            if(ch == 'А' || ch == 'а'){
                cnt++;
            }
            if (Character.isWhitespace(ch)){
                if(cnt == 3){
                    answer++;
                }
                cnt = 0;
            }
        }
        return answer;
    }
}
