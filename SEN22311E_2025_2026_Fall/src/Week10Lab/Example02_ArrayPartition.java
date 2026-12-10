package Week10Lab;

import java.util.Arrays;

public class Example02_ArrayPartition {

    public static boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if(sum % 2 == 1) return false;

        int target = sum / 2;

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for(int x : nums ){
            for(int i = target; i >= x; i--){
                dp[i] = dp[i] || dp[i-x];
            }
        }
        for(int i = 0; i < dp.length; i++){
            System.out.print(dp[i]+" ");
        }
        System.out.println();
        return dp[target];



    }

    public static void main(){

        int arr[] = {1,5,11,5};

        System.out.println("result = "+ canPartition(arr));
    }
}
