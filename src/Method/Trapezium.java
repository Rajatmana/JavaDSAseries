package Method;

import java.util.Scanner;

public class Trapezium {

    public static double area(double a, double b, double h) {
        return ((a + b) * h) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first parallel side: ");
        double a = sc.nextDouble();

        System.out.print("Enter second parallel side: ");
        double b = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        double result = area(a, b, h);

        System.out.println("Area of the trapezium is: " + result);

        sc.close();
    }
}