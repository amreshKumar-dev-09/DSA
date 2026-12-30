// Time Complexity = O(2n) == O(n)
// Space Complexity = O(1)

public class Optimal{
    public static void main(String[] args){
        int[] arr = {2, 2, 1, 3, 2, 3, 1, 2, 2};

        findMajority(arr);
    }

    public static void findMajority(int[] arr){

        int num = 0;
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            
            if(count == 0){
                num = arr[i];
                count++;
            }

            else if(arr[i] == num){
                count++;
            }
            else{
                count--;
            }
        }

        int cnt = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == num){
                cnt ++;
            }
        }

        if(cnt > arr.length/2){
            System.out.println("Majority Element: " + num + " Frequency: " + cnt);
        }
    }
}