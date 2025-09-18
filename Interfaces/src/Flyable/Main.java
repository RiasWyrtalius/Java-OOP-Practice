package Flyable;

public class Main {
    public static void main(String[] arg) {

        Flyable[] flyables = {
                new Airplane(),
                new Spacecraft(),
                new Helicopter()
        };

        for (Flyable f : flyables) {
            f.fly_obj();
        }
    }
}
