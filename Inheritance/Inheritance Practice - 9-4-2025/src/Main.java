public class Main {
    public static void main(String[] args) {

        Car car = new Car();
        car.drive();

        Motorcycle motorcycle = new Motorcycle();
        motorcycle.brake();

        //display speed
        System.out.println("Vehicle Speed:");
        System.out.println("Car: " + car.speed);
        System.out.println("Motorcycle: " + motorcycle.speed);

        //display Vehicle Parts
        System.out.println("Vehicle Parts:\n");
        System.out.println("Car:");
        System.out.println("Wheels: " + car.wheels);
        System.out.println("Doors: " + car.doors);

        System.out.println("\nMotorcycle:");
        System.out.println("Wheels: " + motorcycle.wheels);
        System.out.println("Pedals: " + motorcycle.pedals);
    }
}
