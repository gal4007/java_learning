package StringType;

import java.util.Scanner;

public class num4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = in.nextLine();

        str = stringLover(str);

        System.out.println("Ответ: " + str);
    }

    public static String stringLover(String str){
        StringBuffer newStr = new StringBuffer();

        for(int i = 0; i < str.length(); i++){
            char ch = (char) str.charAt(i);

            if (ch >= 'А' && ch <= 'Я') {
                newStr.append(Character.toLowerCase(ch));
            } else {
                newStr.append(ch);
            }
        }
        str = newStr.toString();
        return str;
    }
}
