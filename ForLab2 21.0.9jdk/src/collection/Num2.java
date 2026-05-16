package collection;

import java.util.ArrayDeque;

public class Num2 {
    public static void main(String[] args) {
        String str = "9 $ 8  5 - ^";

        System.out.println(str + " = " + calculation(str));

        str = "3 4 + 2 *";

        System.out.println(str + " = " + calculation(str));

        str = "6 2 / 3 4 * +";

        System.out.println(str + " = " + calculation(str));
    }

    public static double calculation(String string){
        double answer;

        ArrayDeque<Double> numbers = new ArrayDeque<>();

        String[] tokens = string.trim().split("\\s+");

        for (int i = 0; i < tokens.length; i++){
            if (tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/") || tokens[i].equals("$") || tokens[i].equals("^")){
                double a, b;

                switch (tokens[i]){
                    case "+":
                        a = numbers.pop();

                        b = numbers.pop();

                        numbers.push(b + a);
                        break;

                    case "-":
                        a = numbers.pop();

                        b = numbers.pop();

                        numbers.push(b - a);
                        break;

                    case "*":
                        a = numbers.pop();

                        b = numbers.pop();

                        numbers.push(b * a);
                        break;

                    case "/":
                        a = numbers.pop();

                        b = numbers.pop();

                        numbers.push(b / a);
                        break;

                    case "$":
                        a = numbers.pop();

                        numbers.push(Math.sqrt(a));
                        break;

                    case "^":
                        a = numbers.pop();

                        b = numbers.pop();

                        numbers.push(Math.pow(b, a));
                        break;
                }
            }
            else{
                numbers.push(Double.parseDouble(tokens[i]));
            }
        }
        return numbers.peek();
    }
}
