package Method;

import java.util.Scanner;

public class Divisible {

    public static String check(int n) {
        return (n % 3 == 0 && n % 5 == 0 && n % 7 == 0)
                ? "Divisible by 3, 5 and 7"
                : "Not divisible by 3, 5 and 7";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println(check(n));

        sc.close();
    }
}
