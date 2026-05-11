package oop.turtleGraphics;

import java.awt.Color;

public class Turtle {

    // координаты позиции черепахи
    private double x, y;

    // текущее направление в градусах от оси X против часовой стрелки (полярный угол)
    private double angle;

    // цвет пера
    private Color penColor;

    // радиус пера
    private double penRadius;

    // состояние пера (поднято / опущено)
    private boolean isPenUp;

    // конструктор с параметрами
    public Turtle(double x, double y, double angle, Color penColor) {
        this.x = x;
        this.y = y;
        this.angle = angle;
        this.penColor = penColor;
    }

    // конструктор по умолчанию
    public Turtle() {
        this(0.5, 0.5, 0.0, Color.BLACK);
        this.x = 0.5;
        this.y = 0.5;
        this.angle = 0;
        this.penColor = Color.BLACK;
        this.penRadius = 0.005;
        this.isPenUp = false;
    }

    // передвинуть черепаху вперед на заданное расстояние, учитывая текущее положение черепахи и направление  
    // (если перо опущено, на экране нужно начертить отрезок из исходной точки в конечную)
    // для вычисления новых координат используйте полярную систему координат, см. описание по ссылке https://goo.gl/cnfmPF
    public void forward(double distance) {
        double oldX = x;
        double oldY = y;

        x += distance * Math.cos(Math.toRadians(angle));
        y += distance * Math.sin(Math.toRadians(angle));

        if (!isPenUp) {
            StdDraw.setPenColor(penColor);
            StdDraw.setPenRadius(penRadius);
            StdDraw.line(oldX, oldY, x, y);
        }
    }

    // передвинуть черепаху назад на заданное расстояние
    public void backward(double  distance) {
        forward(-distance);
    }

    // повернуть черепаху на указанное количество градусов направо
    public void right(double degrees) {
        this.angle -= degrees;
    }

    // повернуть черепаху на указанное количество градусов налево
    public void left(double degrees) {
        this.angle += degrees;
    }

    // переместить черепаху в заданную позицию
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // опустить перо
    public void down() {
        this.isPenUp = false;
    }

    // поднять перо
    public void up() {
        this.isPenUp = true;
    }

    // установить цвет пера
    public void setPenColor(Color color) {
        this.penColor = color;
    }

    // установить толщину пера
    public void setPenRadius(double radius) {
        this.penRadius = radius;
    }

} 