package Arrays;

import java.util.Scanner;

public class out_in_arrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//       int [] arr = {2,34,43,-23,4,22};
//       for (int i=0;i<arr.length;i++){
//          System.out.println(+arr[i] );}
//       int i=0;
//
//        while(i<arr.length){
//            System.out.println(arr[i]);
//            i++;
//        }
        int[] meow=new int[7];
        // input Method 1
        for (int i=0;i<meow.length;i++)
        {
            int x  =sc.nextInt();
            meow[i]=x;
        }
        for (int i=0;i<meow.length;i++)
        {
            System.out.print(meow[i]*2 + " ");
        }




    }
}
