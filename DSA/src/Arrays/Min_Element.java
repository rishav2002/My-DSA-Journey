package Arrays;

import java.util.Scanner;

public class Min_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int n = sc.nextInt();
        int [] arr = new int[n];
        int min = Integer.MAX_VALUE;
        System.out.println("enter the elements of the array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < min) {
                min = arr[i];
            }

        }

        System.out.println("The minimum element is: " + min);
    }
}
