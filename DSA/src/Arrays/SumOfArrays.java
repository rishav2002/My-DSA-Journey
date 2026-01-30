package Arrays;

import java.util.Scanner;

public class SumOfArrays {
    public static void main(String[] args) {
        System.out.print("enter the size of the array");
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int sum=0;
        int [] x=new int [n];
        for(int i=0;i<n;i++){
            x[i]=sc.nextInt();
            sum+=x[i];
        }
        System.out.println("The sum of the elements of the array is : "+sum);
    }
}
