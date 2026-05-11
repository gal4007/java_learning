package oop;

import java.util.Scanner;

public class num2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество точек:");
        int n = in.nextInt();

        System.out.println("Введите расстояние d: ");
        double d = in.nextDouble();

        Point3d[] points =  new Point3d[n];

        for (int i = 0; i < n; i++){
            points[i] = new Point3d(Math.random(), Math.random(), Math.random());
        }

        int pairCount = 0;
        double minDistance = Double.MAX_VALUE;
        int bestIdx1 = -1, bestIdx2 = -1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dist = points[i].getEuclideanDistanceTo(points[j]);

                if (dist < d) {
                    pairCount++;
                }

                if (dist < minDistance) {
                    minDistance = dist;
                    bestIdx1 = i;
                    bestIdx2 = j;
                }
            }
        }

        System.out.println("Количество пар точек, расстояние между которыми меньше d: " + pairCount);

        if (n >= 2) {
            System.out.println("Координаты ближайших точек:");
            System.out.println(bestIdx1 + " " + points[bestIdx1]);
            System.out.println(bestIdx2 + " " + points[bestIdx2]);
            System.out.println("Расстояние между ближайшими точками: " + minDistance);
        }

        Point3d massCenter = getCenterMass(points);
        System.out.println("Центр масс всех точек: " + massCenter);
    }

    public static Point3d getCenterMass(Point3d[] points) {
        if (points.length == 0){
            return new Point3d(0, 0, 0);
        }

        double sumX = 0, sumY = 0, sumZ = 0;
        for (Point3d p : points) {
            sumX += p.getX();
            sumY += p.getY();
            sumZ += p.getZ();
        }
        int count = points.length;
        return new Point3d(sumX / count, sumY / count, sumZ / count);
    }
}
