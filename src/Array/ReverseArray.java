package Array;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        reverseArr(arr);
    }
    public static void reverseArr(int[] a) {
        for(int i=0; i<a.length; i++) {
            System.out.print(a[a.length-i-1] + " ");
        }
    }
}
