import java.awt.Color;

public abstract class Shape{
    protected Color color;
    protected Color backGroundColor;


    public Shape(){
        this.color = color.black;
        this.backGroundColor = Color.white;
    }

    //установить цвет
    public void setColor(Color color) {
        this.color = color;
    }

    //установить фоновый цвет
    public void setBackGroundColor(Color backGoundColor){
        this.backGroundColor = backGoundColor;
    }

    //получить периметр
    public abstract double getPerimetr();

    //получить площадь
    public abstract double getArea();

    //отрисовать фигуру на экране
    public abstract void draw();


}
