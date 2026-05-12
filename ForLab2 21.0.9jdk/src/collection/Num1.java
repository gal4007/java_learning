package collection;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.Scanner;

public class Num1 {

    public static void main(String[] args) throws FileNotFoundException {
        String bad = "data/mistake.html";
        String good  = "data/corect.html";

        System.out.println(validateHTML(bad));
        System.out.println(validateHTML(good));
    }

    public static boolean validateHTML(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner in = new Scanner(file);
        String content = in.useDelimiter("\\Z").next();
        in.close();

        ArrayDeque<String> tegs = new ArrayDeque<>();

        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);

            if (c == '<') {
                boolean closeTeg = false;
                boolean singleTeg = false;
                int j = i + 1;

                if (j >= content.length()) break;

                // 1. Проверяем, не закрывающий ли это тег
                if (content.charAt(j) == '/') {
                    closeTeg = true;
                    j++;
                }

                StringBuilder teg = new StringBuilder();
                // 2. Читаем имя тега
                while (j < content.length()) {
                    char ch = content.charAt(j);
                    // Если встретили разделитель то имя тега закончилось
                    if (ch == '>' || ch == ' ' || ch == '/') {
                        break;
                    }
                    teg.append(ch);
                    j++;
                }

                // проверяем не одиночный ли тег
                while (j < content.length() && content.charAt(j) != '>') {
                    if (content.charAt(j) == '/') {
                        singleTeg = true;
                    }
                    j++;
                }

                i = j;
                String tagName = teg.toString();

                if (!tagName.isEmpty() && !singleTeg) {
                    if (closeTeg) {
                        if (!tegs.isEmpty() && tegs.peek().equals(tagName)) {
                            tegs.pop();
                        } else {
                            return false;
                        }
                    } else {
                        tegs.push(tagName);
                    }
                }
            }
        }

        if (tegs.isEmpty()) {
           return true;
        } else {
            return false;
        }
    }
}
