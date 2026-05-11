import java.awt.Color;

public class ShapeTester {
    public static void main(String[] args) {
        StdDraw.setXscale(-100, 100);
        StdDraw.setYscale(-100, 100);

        //Создание точек для треугольников
        Point2d p1 = new Point2d(-50, -50, Color.BLACK);
        Point2d p2 = new Point2d(50, -50, Color.BLACK);
        Point2d p3 = new Point2d(0, 50, Color.BLACK);

        //Создание основного треугольника
        Triangle mainTriangle = new Triangle(p1, p2, p3, Color.BLUE, Color.CYAN);

        //Использование конструктора копирования
        Triangle copiedTriangle = new Triangle(mainTriangle);
        copiedTriangle.setColor(Color.RED);
        copiedTriangle.setBackGroundColor(new Color(255, 200, 200));

        //метод перемещения
        copiedTriangle.move(30, 20); // Сдвигаем копию вправо и вверх

        Point2d insidePoint = new Point2d(0, 0, Color.GREEN);
        Point2d outsidePoint = new Point2d(80, 80, Color.RED);

        System.out.println("--- Тестирование треугольников ---");
        System.out.println("Оригинал: " + mainTriangle.toString());
        System.out.println("Копия (сдвинута): " + copiedTriangle.toString());
        System.out.println("Площадь оригинала: " + mainTriangle.getArea());
        System.out.println("Периметр оригинала: " + mainTriangle.getPerimetr());

        // Проверка вхождения точки
        System.out.println("Точка (0,0) внутри оригинала? " + mainTriangle.contains(insidePoint));
        System.out.println("Точка (80,80) внутри оригинала? " + mainTriangle.contains(outsidePoint));

        // Проверка пересечения
        System.out.println("Треугольники пересекаются? " + mainTriangle.overlaps(copiedTriangle));

        //Отрисовка фигур на экране
        mainTriangle.draw();   // Отрисовка первого треугольника
        copiedTriangle.draw(); // Отрисовка перемещенной копии

        StdDraw.setPenRadius(0.02);
        insidePoint.draw();
        outsidePoint.draw();

        StdDraw.show();
    }
}