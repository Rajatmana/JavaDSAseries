package Array;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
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
        search(arr, target);
    }
    public static void search(int[] a, int t) {
        int originalIndex = -1;

        // Find original index
        for (int i = 0; i < a.length; i++) {
            if (a[i] == t) {
                originalIndex = i;
                break;
            }
        }
        Arrays.sort(a);
        int start = 0, end = a.length-1;
        int mid;
        while(start <= end) {
            mid = (start+end)/2;
            if(a[mid] == t){
                System.out.println(mid);
                return;
            }
            else if(t > a[mid]) {
                start = mid+1;
            }
            else {
                end = mid-1;
            }
        }
        System.out.println("Not Found");
    }
}
