package Shapes;

public class Circle implements Shape{

    //A = pi * r^2
    double radius;

    //CONSTRUCTOR
    public Circle(double radius) {
        this.radius = radius;
    }

    //METHOD
    @Override
    public double getArea() {
        return Math.PI * (radius * radius);
    }
}
