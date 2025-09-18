package Shapes;

public class Triangle implements Shape{

    //A = h(base height) * base / 2
    double height;
    double base;

    //CONSTRUCTOR
    public Triangle(double height, double base) {
        this.height = height;
        this.base = base;
    }

    //METHOD
    @Override
    public double getArea() {
        return (height * base) / 2;
    }
}
