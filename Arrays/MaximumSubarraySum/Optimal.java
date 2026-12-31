// Time Complexity = O(n)
// Space Complexity = O(1)

public class Optimal{
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};

        FindMaximumSubarraySum(arr);
    }

    public static void FindMaximumSubarraySum(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;

        int ansStart = 0;
        int ansEnd = 0;
        int start = 0;

        for(int i = 0; i < arr.length; i++){

            if(sum == 0){
                start = i;
            }

            sum += arr[i];

            if(sum > maxSum){
                maxSum = sum;
                ansStart = start;
                ansEnd = i;
            }

            if(sum < 0){
                sum = 0;
            }

        }
        System.out.println("Maximum subarray sum: " + maxSum);

        System.out.print("Maximum subarray: " );
        for(int i = ansStart; i <= ansEnd; i++){
            System.out.print(arr[i] + " ");
        }

    }
}