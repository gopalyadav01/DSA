package OOPS;

public class PassingClassToMethods {
    public static class Car{
        double length;
        String name;
        String Type;
        int seats;
    }
    public static void main(String[] args) {

        Car c = new Car();
        c.length= 4;
        c.seats= 7;
        c.Type = "Roxx";
        c.name = "Thar";

        change(c);
        System.out.println(c.length);
    }

    private static void change(Car c) {
        c.length = 5.5;
    }
}
