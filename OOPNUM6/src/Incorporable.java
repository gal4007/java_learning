public interface Incorporable {
    //проверка ли точка на границе или внутри
    boolean contains(Point2d p);

    //проверка находится ли переданная фигура внутри заданной фигуры
    boolean contains(Incorporable shape);

    //проверка пересекаются ли переданная фигура и заданная фигура
    boolean overlaps(Incorporable shape);
}
