package oop.num7;

public class GeomProgression extends Progression {
    protected long b; //постоянный знаменатель

    //конструкто по умолчанию
    GeomProgression(){
        cur = first = 2;
        this.b = 2;
    }

    GeomProgression(long start, long step){
        first = start;
        cur = first;
        b = step;
    }

    @Override
    protected long nextValue() {
        cur *= b;
        return cur;
    }
}
