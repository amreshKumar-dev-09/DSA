// Time Complexity = O(2n) == O(n)
// Space Complexity = O(n)

import java.util.HashMap;

public class Better{
    public static void main(String[] args){
        int[] arr = {2, 2, 1, 3, 2, 3, 1, 2, 2};

        findMajority(arr);
    }

    public static void findMajority(int[] arr){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for(int n : map.keySet()){
            if(map.get(n) > arr.length/2){
                System.out.println("Majority Element: " + n + " Frequency: " + map.get(n));
            }
        }
    }
}