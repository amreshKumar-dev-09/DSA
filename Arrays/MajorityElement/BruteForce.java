// Time Complexity = O(n^2)
// Space Complexity = O(1)

public class BruteForce{
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 3, 2, 3, 1, 2, 2};

        findMajority(arr);
    }

    public static void findMajority(int[] arr){

        for(int i = 0; i < arr.length; i++){

            int count = 0;

            for(int j = 0; j < arr.length; j++){

                if(arr[j] == arr[i]){
                    count++;
                }

            }

            if(count > arr.length/2){
                System.out.println("Majority Element: " + arr[i] + " Frequency: " + count);
                break;
            }
        }
        
    }

}