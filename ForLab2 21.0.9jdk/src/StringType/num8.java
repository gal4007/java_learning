package StringType;

import java.util.Scanner;

public class num8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите символ: ");
        char ch = in.next().charAt(0);
        in.nextLine();

        System.out.print("Введите строку: ");
        String str = in.nextLine();

        StringBuffer newStr = new StringBuffer();

        for(int i =0 ; i < str.length(); i++){
            char c = (char) str.charAt(i);

            if(c == ch){
                newStr.append(c);
                newStr.append(c);
            }
            else {
                newStr.append(c);
            }
        }

        str = newStr.toString();
        System.out.println("Ответ: " + str);
    }
}
