// Time Complexity = O(2n) == O(n)
// Space Complexity = O(n)

import java.util.ArrayList;

public class BruteForce {
    public static void main(String[] args){
        int[] arr = {3, 1, -2, -5, 2, -4};

        rearrangeArrayElements(arr);
    }

    public static void rearrangeArrayElements(int[] arr){
        ArrayList<Integer> positive = new ArrayList<>(); //O(arr.length/2)
        ArrayList<Integer> negative = new ArrayList<>(); //O(arr.length/2)

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < 0){
                negative.add(arr[i]);
            }
            else{
                positive.add(arr[i]);
            }
        }

        for(int i = 0; i < arr.length/2; i++){
            arr[i*2] = positive.get(i);
            arr[i*2 + 1] = negative.get(i);
        }

        for(int n : arr){
            System.out.print(n + " ");
        }
    }
}
