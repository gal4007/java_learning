package oop.num7;


public class TestProgression {
    public static void main(String[] args) {
        long start = 1, step = 2;
        GeomProgression gp = new GeomProgression(start,step);

        System.out.println("Демонстрация работы GeomProgression: ");
        System.out.println("первое число = " + start + " шаг прогрессии = " + step);

        gp.printProgression(10);


        long num1 = 1, num2 = 2;
        DigitProgression dp = new DigitProgression(num1, num2);

        System.out.println();
        System.out.println("Демонстрация работы DigitProgression: ");
        System.out.println("первое число = " + num1 + " второе число = " + num2);

        dp.printProgression(10);
    }
}
