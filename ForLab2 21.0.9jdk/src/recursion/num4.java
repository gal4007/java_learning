package recursion;

import java.io.File;
import java.util.Scanner;

public class num4 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите путь к папке: ");
        String path = in.nextLine();

        System.out.print("Введите имя файла: ");
        String Name = in.nextLine();

        File root = new File(path);

        if (!root.exists()) {
            System.out.println("Ошибка: Такого объекта не существует");
            return;
        }

        System.out.println("Результаты поиска: ");
        findFiles(root, Name);
    }

    public static void findFiles(File cur, String fileName) {
        if (cur.getName().equals(fileName)) {
            System.out.println(cur.getAbsolutePath());
        }

        if (cur.isDirectory()) {
            File[] contents = cur.listFiles();

            if (contents != null) {
                for (int i = 0; i < contents.length; i++) {
                    findFiles(contents[i], fileName);
                }
            }
        }
    }
}