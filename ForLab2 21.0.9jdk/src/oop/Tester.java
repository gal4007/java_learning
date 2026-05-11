package oop;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Введите x, y, z для точки 1: ");
        Point3d p1 = new Point3d(in.nextDouble(), in.nextDouble(), in.nextDouble());

        System.out.println("Введите x, y, z для точки 2: ");
        Point3d p2 = new Point3d(in.nextDouble(), in.nextDouble(), in.nextDouble());

        System.out.println("Введите x, y, z для точки 3: ");
        Point3d p3 = new Point3d(in.nextDouble(), in.nextDouble(), in.nextDouble());

        System.out.println("Точки: " + p1 + ", " + p2 + ", " + p3);

        if (p1.equals(p2) || p2.equals(p3) || p1.equals(p3)) {
            System.out.println("Ошибка: есть совпадающие точки. Треугольник невозможен.");
        }
        else {
            double area = computeArea(p1, p2, p3);

            if (area != -1) {
                System.out.printf("Площадь треугольника: %.2f\n", area);
            }
            else {
                System.out.println("Фигура не является треугольником (точки на одной прямой).");
            }
        }

        in.close();
    }

    public static boolean isTriangle(Point3d p1, Point3d p2, Point3d p3) {
        double a = p1.getEuclideanDistanceTo(p2);
        double b = p2.getEuclideanDistanceTo(p3);
        double c = p3.getEuclideanDistanceTo(p1);

        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    public static double computeArea(Point3d p1, Point3d p2, Point3d p3) {
        if (!isTriangle(p1, p2, p3)) {
            return -1;
        }
        double a = p1.getEuclideanDistanceTo(p2);
        double b = p2.getEuclideanDistanceTo(p3);
        double c = p3.getEuclideanDistanceTo(p1);

        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
