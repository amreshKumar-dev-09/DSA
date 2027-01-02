// Time Complexity = O(2n) == (n)
// Space Complexity = O(n)

import java.util.ArrayList;

public class AlternateNumbers {
    public static void main(String[] args){
        int[] arr = {3, 1, -2, 5, 2, -4};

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

        if(positive.size() > negative.size()){
            for(int i = 0; i < negative.size(); i++){

                arr[i*2] = positive.get(i);
                arr[i*2 + 1] = negative.get(i);
            }

            int index = negative.size() * 2;
            for(int i = negative.size(); i < positive.size(); i++){
                arr[index] = positive.get(i);
                index++;
            }
        }
        else{
            for(int i = 0; i < positive.size(); i++){

                arr[i*2] = positive.get(i);
                arr[i*2 + 1] = negative.get(i);
            }

            int index = positive.size() * 2;
            for(int i = positive.size(); i < negative.size(); i++){
                arr[index] = negative.get(i);
                index++;
            }
        }

        for(int n : arr){
            System.out.print(n + " ");
        }
    }
    
}
