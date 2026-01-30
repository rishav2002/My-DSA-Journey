package Arrays;


import java.util.Scanner;

public class Neg_ele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array");
        int n = sc.nextInt();
        int[] x = new int[n];
        System.out.println("enter the elements of the array");
        for (int i = 0; i < x.length; i++) {
            x[i] =sc.nextInt();

            }
        for (int i = 0; i < x.length; i++) {
            if (x[i] < 0) {
                System.out.print(x[i]);
            }
        }
        }
    }

