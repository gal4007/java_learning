package oop;

public class Point2d {

    // Свойства
    private int x;
    private int y;

    // Конструктор, зависящий от двух аргументов
    public Point2d(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Конструктор по умолчанию
    public Point2d() {
        // данная конструкция вызовет конструктор с двумя параметрами типа int
        this(0, 0);
    }

    // Методы получения доступа к координатам
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    // Методы изменения координат
    public void setX(int value) {
        this.x = value;
    }

    public void setY(int value) {
        this.y = value;
    }

    public boolean equals(Point2d other) {
        return this.x == other.getX() && this.y == other.getY();
    }
}