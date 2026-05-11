public interface Processable {
    //построение наименьшей фигуры, содержащей две заданных
    Processable getUnion(Processable other);

    //построение фигуры, являющейся пересечением двух фигур
    Processable getIntersection(Processable other);
}
