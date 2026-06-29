package Array;

import java.util.Scanner;

public class PrintElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        printArray(arr);
    }
    public static void printArray(int[] a) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements: ");
        for(int i=0; i<a.length; i++) {
            a[i] = sc.nextInt();
        }
        for(int i=0; i<a.length; i++) {
            System.out.print(a[i]+" ");
        }
    }
}
