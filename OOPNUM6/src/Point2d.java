import java.awt.*;

class Point2d extends Point3d {

    private Color pointColor; //цвет точки

    //установить цвет точки
    public void setPointColor(Color color) {
        this.pointColor = color;
    }

    public Color getColor(){
        return this.pointColor;
    }

    // создание точки на плоскости
    public Point2d(double x, double y, Color color) {
        super(x, y, 0);

        this.pointColor = color;
    }

    //отрисовка точки на холсте
    public void draw() {
        StdDraw.setPenColor(this.pointColor);

        StdDraw.point(this.getX(), this.getY());
    }

    //изменение координат
    public void move(double dx, double dy) {
        super.setX(getX() + dx);
        super.setY(getY() + dy);
    }

    //поворот точки на заданный угол относительно начала координат
    void turn(double alpha) {
        double oldX = getX();
        double oldY = getY();

        super.setX(oldX * Math.cos(alpha) - oldY * Math.sin(alpha));
        super.setY(oldX * Math.sin(alpha) + oldY * Math.cos(alpha));
    }


    //получить дистанцию между двумя точками
    public double getDistance(Point2d other) {
        double dx = getX() - other.getX();
        double dy = getY() - other.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
    
}
