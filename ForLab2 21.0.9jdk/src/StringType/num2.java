package StringType;

import java.util.Scanner;

public class num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        StringBuffer s = new StringBuffer();

        System.out.print("Введите строку: ");
        String str = new String();
        str = in.nextLine();


        for (int i = 0; i < str.length(); i++) {
            s.append(str.charAt(i));

            s.append(" ");
            }
        System.out.println("Ответ: " + s.toString());
    }
}