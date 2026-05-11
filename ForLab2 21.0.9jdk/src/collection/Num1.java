package collection;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
    УЧИТЫВАТЬ:
        1. добавлять только имя тега(а не всю строку целиком)
        2. в теге есть пробел -> добавлять тег до пробела
        3. тег заканчивается на "/>" -> игнорировать тег
        4. тег начинается на "</" -> {не добавлять в стек, достать верхний элемент, проверка совпадает ли верхний с текущим закрывающим}
    АЛГОРИТМ:
        1.искать "<"
        2.читать до ">"
        3.проверка на окончание "/>" (игнорировать)
        4.проверка на начало "</" (проверка и pop)
        5. имя тега отправить в стек


???а если комментарии
 */

public class Num1 {
    private int maxSize; // размер стека
    private String[] stackArray; //стек
    private int top; //вершина стека

    //вершина стека
    public Num1(int s) {
        maxSize = s;
        stackArray = new String[maxSize];
        top = -1;
    }

    //метод возращает элемент на вершину
    public void push(String j) {
        stackArray[++top] = j;
    }

    //вытолкнуть элемент с вершины стека
    public String pop() {
        return stackArray[top--];
    }

    //вернуть элемент с вершины не выталкивая его из стека
    public String peek() {
        return stackArray[top];
    }

    //true если стек пуст
    public boolean isEmpty() {
        return (top == -1);
    }

    //true если стек полон
    public boolean isFull() {
        return (top == maxSize-1);
    }

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("data/osnov.html");
        Scanner in = new Scanner(file);

        String content = in.useDelimiter("\\Z").next();

        in.close();
        System.out.println(content);
    }
}
