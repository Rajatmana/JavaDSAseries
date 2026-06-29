package Array;

import java.util.Scanner;

public class FindSecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(secondLargest(arr));
    }
    public static int secondLargest(int[] a){
        int largest = Integer.MIN_VALUE;
        int secondLargest = largest;
        for(int i=0; i<a.length; i++) {
            if(a[i] > largest) {
                secondLargest = largest;
                largest = a[i];
            } else if (a[i] < largest && a[i] > secondLargest) {
                secondLargest = a[i];
            }
        }
        System.out.println("Largest Element: " + largest);
        return secondLargest;
    }
}
