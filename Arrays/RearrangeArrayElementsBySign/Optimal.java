// Time Complexity = O(n)
// Space Complexity = O(n)

public class Optimal{
    public static void main(String[] args){
        int[] arr = {3, 1, -2, -5, 2, -4};

        rearrangeArrayElements(arr);
    }

    public static void rearrangeArrayElements(int[] arr){
        int[] ans = new int[arr.length];
        int negIndex = 1;
        int posIndex = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < 0){
                ans[negIndex] = arr[i];
                negIndex += 2;
            }
            else{
                ans[posIndex] = arr[i];
                posIndex += 2; 
            }
        }

        for(int n : ans){
            System.out.print(n + " ");
        }
    }
}