package Binary_Search;

public class FrequencyOfNumberUsing_BS_Optimal {
    public static void main(String[] args) {
        int[] arr = {2,3,3,3,3,3,4,4,6,8,8,9};
        int target = 3;

        int count = OccuranceofElement(arr,target);
        System.out.println("frequency of " +target+" is "+count);

    }
    public static int OccuranceofElement(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low)/2;
            if (arr[mid] == target) {
                int count =1;
                int left = mid-1;
                while (left >= 0 && arr[left] == target) {
                    count++;
                    left--;
                }
                int right = mid+1;
                while (right < arr.length && arr[right] == target) {
                    count++;
                    right++;
                }
                return count;
            }
            else if (arr[mid] < target) {
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return 0;

    }
}
