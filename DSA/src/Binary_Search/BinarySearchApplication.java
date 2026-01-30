package Binary_Search;

public class BinarySearchApplication {
    public static void main(String[] args) {
        int [] arr = {2,4,5,8,10,12,16};
        int target = 12;
        int result = BinarySearch(arr,target);
        System.out.println(result);
    }
    public static int BinarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + (high-low) / 2);
            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else if (arr[mid] > target) {
                high = mid - 1;
            }


        }
        return -1;
    }




}
