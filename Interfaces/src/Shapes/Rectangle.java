package Shapes;

public class Rectangle implements Shape{

    //A = w * l
    double width;
    double length;

    //CONSTRUCTOR
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    //METHOD
    @Override
    public double getArea() {
        return width * length;
    }
}
