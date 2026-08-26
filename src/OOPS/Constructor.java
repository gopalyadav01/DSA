package OOPS;

public class Constructor {
    public static class Car{
        double length;
        String name;
        int seats;

        Car(){ // Default constructor

        }
        Car(int x, String s, double d){
            seats = x;
            name = s;
            length= d;
        }
        void print(){
            System.out.println(seats + " " + name + " " + length);
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car(4,"Honda",4.3);
        c1.print();
        Car c2 = new Car(2,"Thar",4.9);
        c2.print();
    }
}
