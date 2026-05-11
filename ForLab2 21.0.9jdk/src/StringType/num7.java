package StringType;

import java.util.Scanner;

public class num7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число N1: ");
        int n1 = in.nextInt();
        System.out.print("Введите число N2: ");
        int n2 = in.nextInt();
        in.nextLine();

        System.out.print("Введите строку S1: ");
        String s1 = in.nextLine();
        System.out.print("Введите строку S2: ");
        String s2 = in.nextLine();


        String answer = combineStrings(s1, s2, n1, n2);
        System.out.println("Ответ: " + answer);
    }

    public static String combineStrings(String s1, String s2, int n1, int n2) {
        String part1 = s1.substring(0, Math.min(s1.length(), n1));

        int startIndex = Math.max(0, s2.length() - n2);
        String part2 = s2.substring(startIndex);

        return part1 + part2;
    }
}
