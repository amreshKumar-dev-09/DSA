// Time Complexity = O(n).
// Space Complexity = O(n)
// Theoretical worst-case HashSet: Time O(n²), Space O(n)

// Tree set(Time Complexity) = O(n log n) because tree set uses red black tree algorithm;

import java.util.Set;
import java.util.TreeSet;

public class BruteForce {

    public static int removeDuplicates(int[] arr) {

        Set<Integer> set = new TreeSet<>();

        int index = 0;

        for(int nums : arr){

            if(!set.contains(nums)){

                set.add(nums);

                arr[index] = nums;

                index++;
            }
        }

        return index;
    }

    public static void main(String a[]) {

        int arr[] = {0,0,1,1,1,2,2,3,3,4};

        int k = removeDuplicates(arr);

        System.out.println("k = " + k);

        for(int i = 0; i < k; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
