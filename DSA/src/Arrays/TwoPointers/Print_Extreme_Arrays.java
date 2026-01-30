package Arrays.TwoPointers;

public class Print_Extreme_Arrays {
    public static void main(String[] args) {
        int[] arr = {92,21,23,3,5,23,34,86,45,43,23};
        int[] x;
        x = ExtremeElements(arr);


    }
    public static int[] ExtremeElements(int[] arr) {
        int Left=0;
        int Right=arr.length-1;
        while(Left<Right){
            System.out.print(arr[Left]+" ");
            Left++;
            System.out.print(arr[Right] +" ");
            Right--;
        }
        return arr;
    }
}
