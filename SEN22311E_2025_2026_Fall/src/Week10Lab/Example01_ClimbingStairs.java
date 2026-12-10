package Week10Lab;

import java.util.Arrays;

public class Example01_ClimbingStairs {


    public static int fibbonacci(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        memo[0] = 1;
        memo[1] = 1;
        fibResolve(n, memo);
        return memo[n];
    }
    public static int fibResolve(int n, int[] memo){
        if(n <= 1) return 1;
        if(memo[n] != -1) return memo[n];

        memo[n] = fibResolve(n - 1, memo)
                + fibResolve(n - 2, memo);
        return memo[n];

    }
    public static void main(String[] args) {
        System.out.printf(""+ fibbonacci(5));

    }
}
