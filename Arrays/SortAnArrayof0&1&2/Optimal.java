// Time Complexity = O(n)
// Space Complexity = O(1)

public class Optimal{
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 0, 1, 2, 1, 2, 0, 0, 1};

        sort(arr);
    }

    public static void sort(int[] arr){
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while(mid <= high){
            if(arr[mid] == 0){
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++;
                mid++;
            }

            else if(arr[mid] == 1){
                mid++;
            }
            
            else{
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;

                high--;
            }
        }

        for(int n : arr){
            System.out.print(n + " ");
        }
    }
}