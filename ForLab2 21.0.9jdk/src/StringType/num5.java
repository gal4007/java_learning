package StringType;

import java.util.Scanner;

public class num5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String str = in.nextLine();

        StringBuilder result = new StringBuilder();

        result.append(str.charAt(0));

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                result.append(str.charAt(i));
            }
        }

        System.out.println("Ответ: " + result.toString());
    }
}
