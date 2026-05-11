import java.awt.Color;

public class Triangle extends Shape implements Movable, Incorporable {
    private Point2d firstPoint;
    private Point2d secondPoint;
    private Point2d thirdPoint;

    // Конструктор
    public Triangle(Point2d firstPoint, Point2d secondPoint, Point2d thirdPoint, Color color, Color backgroundColor) {
        this.firstPoint = firstPoint;
        this.secondPoint = secondPoint;
        this.thirdPoint = thirdPoint;
        this.color = color;
        this.backGroundColor = backGroundColor;
    }


    public Triangle(Triangle other) {
        this.firstPoint = new Point2d(other.firstPoint.getX(), other.firstPoint.getY(), other.firstPoint.getColor());
        this.secondPoint = new Point2d(other.secondPoint.getX(), other.secondPoint.getY(), other.secondPoint.getColor());
        this.thirdPoint = new Point2d(other.thirdPoint.getX(), other.thirdPoint.getY(), other.thirdPoint.getColor());
        this.color = other.color;
        this.backGroundColor = other.backGroundColor;
    }

    // Периметр (пункт 4)
    @Override
    public double getPerimetr() {
        return firstPoint.getDistance(secondPoint) + secondPoint.getDistance(thirdPoint) + thirdPoint.getDistance(firstPoint);
    }

    // Площадь (пункт 4)
    @Override
    public double getArea() {
        double pp = getPerimetr() / 2;
        return Math.sqrt(pp * (pp - firstPoint.getDistance(secondPoint)) *
                (pp - secondPoint.getDistance(thirdPoint)) *
                (pp - thirdPoint.getDistance(firstPoint)));
    }

    // Отрисовка фигуры
    @Override
    public void draw() {
        double[] x = {firstPoint.getX(), secondPoint.getX(), thirdPoint.getX()};
        double[] y = {firstPoint.getY(), secondPoint.getY(), thirdPoint.getY()};

        StdDraw.setPenColor(backGroundColor);
        StdDraw.filledPolygon(x, y);
        StdDraw.setPenColor(color);
        StdDraw.polygon(x, y);
    }

    @Override
    public void move(double dx, double dy) {
        // Используем метод move() из Point2d, как требует задание
        firstPoint.move(dx, dy);
        secondPoint.move(dx, dy);
        thirdPoint.move(dx, dy);
    }

    // точка внутри треугольника
    @Override
    public boolean contains(Point2d p) {
        double totalArea = this.getArea();
        double area1 = new Triangle(p, firstPoint, secondPoint, color, color).getArea();
        double area2 = new Triangle(p, secondPoint, thirdPoint, color, color).getArea();
        double area3 = new Triangle(p, thirdPoint, firstPoint, color, color).getArea();
        return Math.abs(totalArea - (area1 + area2 + area3)) < 1e-7;
    }

    //треугольник внутри другого
    @Override
    public boolean contains(Incorporable shape) {
        if (shape instanceof Triangle) {
            Triangle t = (Triangle) shape;
            return this.contains(t.firstPoint) && this.contains(t.secondPoint) && this.contains(t.thirdPoint);
        }
        return false;
    }

    @Override
    public boolean overlaps(Incorporable shape) {
        if (!(shape instanceof Triangle)) return false;
        Triangle t = (Triangle) shape;


        Point2d[] m1 = {firstPoint, secondPoint, thirdPoint};
        Point2d[] m2 = {t.firstPoint, t.secondPoint, t.thirdPoint};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (segmentsIntersect(m1[i], m1[(i + 1) % 3], m2[j], m2[(j + 1) % 3])) {
                    return true;
                }
            }
        }

        return this.contains(t) || t.contains(this);
    }

    // проверка пересечения отрезков
    public static boolean segmentsIntersect(Point2d p1, Point2d p2, Point2d p3, Point2d p4) {
        double d = (p4.getY() - p3.getY()) * (p2.getX() - p1.getX()) - (p4.getX() - p3.getX()) * (p2.getY() - p1.getY());
        if (d == 0) return false;
        double ua = ((p4.getX() - p3.getX()) * (p1.getY() - p3.getY()) - (p4.getY() - p3.getY()) * (p1.getX() - p3.getX())) / d;
        double ub = ((p2.getX() - p1.getX()) * (p1.getY() - p3.getY()) - (p2.getY() - p1.getY()) * (p1.getX() - p3.getX())) / d;
        return (ua >= 0 && ua <= 1) && (ub >= 0 && ub <= 1);
    }

    @Override
    public String toString() {
        return "Triangle points: " + firstPoint + ", " + secondPoint + ", " + thirdPoint;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Triangle)) return false;
        Triangle other = (Triangle) obj;
        return firstPoint.equals(other.firstPoint) &&
                secondPoint.equals(other.secondPoint) &&
                thirdPoint.equals(other.thirdPoint);
    }
}