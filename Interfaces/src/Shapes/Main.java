package Shapes;

public class Main {
    //COLORS
    static String B_Green = "\u001b[32;1m";
    static String Reset = "\u001b[0m";

    public static void main(String[] args) {

        //OBJECTS
        Rectangle rectangle = new Rectangle(10, 12);
        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 6);

        System.out.println(B_Green + "Area of a Rectangle: " + Reset + rectangle.getArea());
        System.out.println(B_Green + "Area of a Circle: " + Reset + circle.getArea());
        System.out.println(B_Green + "Area of a Triangle: " + Reset + triangle.getArea());
    }
}
