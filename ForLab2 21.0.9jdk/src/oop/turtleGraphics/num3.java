package  oop.turtleGraphics;
import java.awt.*;

public class num3 {
    public void drawKochCurve(Turtle turtle, double length, int n) {
        if (n == 0) {
            turtle.forward(length);
        } else {
            drawKochCurve(turtle, length / 3, n - 1);
            turtle.left(-60);
            drawKochCurve(turtle, length / 3, n - 1);
            turtle.left(120);
            drawKochCurve(turtle, length / 3, n - 1);
            turtle.left(-60);
            drawKochCurve(turtle, length / 3, n - 1);
        }
    }

    public static void main(String[] args) {
        Turtle myTurtle = new Turtle(0.2, 0.7, 0.0, Color.BLUE);
        num3 drawer = new num3();

        for (int i = 0; i < 3; i++) {
            drawer.drawKochCurve(myTurtle, 0.6, 3);
            myTurtle.left(-120);
        }
    }
}