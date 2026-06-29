package Array;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target element: ");
        int target = sc.nextInt();
        int get = search(arr, target);
        if(get>=0) {
            System.out.println("Target index: " + get);
        }
    }
    public static int search(int[] a, int t) {
        for(int i=0; i<a.length; i++) {
            if(a[i] == t) {
                return i;
            }
        }
        return -1;
    }
}
