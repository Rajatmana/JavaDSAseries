package Inheritance;

class Vehical {
    public int wheels;
    void print() {
        System.out.println("This is a vehical");
    }
}
class Car extends Vehical{
    int wheels = 2;
    void print1() {
        System.out.println("this is a car");
    }
}
class Bike extends Vehical{
    void print2() {
        System.out.println("This is a Bike");
    }
}
public class Hirerarchical {
    public static void main(String[] args) {
        Car c = new Car();
        c.print1();
        c.print();
        System.out.println(c.wheels);
        Bike b = new Bike();
        b.print2();
        b.print();
    }
}
