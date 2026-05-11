package recursion;

import java.awt.Color;

public class num5 {
    public static void main(String[] args) {
// Настройка графического окна
        int n = 2; // Глубина рекурсии (можно менять)
        StdDraw.setCanvasSize(800, 800);
        StdDraw.setScale(-1.0, 1.0);
        StdDraw.clear(StdDraw.WHITE);
        StdDraw.setPenColor(new Color(65, 105, 225)); // Красивый синий цвет

        // Начальный вызов: центр (0,0), радиус 0.4
        drawSnowflake(n, 0.0, 0.0, 0.4);
    }

    /**
     * Рекурсивный метод для рисования фрактала "Снежинка-2"
     */
    public static void drawSnowflake(int n, double x, double y, double r) {
        if (n == 0) return;

        // 1. Вычисляем координаты вершин шестиугольника
        double[] px = new double[6];
        double[] py = new double[6];
        for (int i = 0; i < 6; i++) {
            // Используем 90 градусов как начальный угол, чтобы вершина смотрела вверх
            double angle = Math.toRadians(90 + i * 60);
            px[i] = x + r * Math.cos(angle);
            py[i] = y + r * Math.sin(angle);
        }

        // 2. Рисуем центральный шестиугольник
        StdDraw.filledPolygon(px, py);

        // 3. Рекурсивно рисуем маленькие шестиугольники на каждой вершине
        if (n > 1) {
            for (int i = 0; i < 6; i++) {
                // Координаты вершины становятся центром нового маленького фрактала
                // Радиус уменьшается (коэффициент 1/3 оптимален для этого узора)
                drawSnowflake(n - 1, px[i], py[i], r / 3.0);
            }
        }
    }
}