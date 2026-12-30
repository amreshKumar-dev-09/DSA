// Time Complexity = O(n^2)
// Space Complexity = O(1)

public class Better{
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};

        FindMaximumSubarraySum(arr);
    }

    public static void FindMaximumSubarraySum(int[] arr){
        int maxSum = 0;

        for(int i = 0; i < arr.length; i++){
            int sum = 0;

            for(int j = i; j < arr.length; j++){
                sum += arr[j];

                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println("Maximum subarray sum: " + maxSum);
    }
}