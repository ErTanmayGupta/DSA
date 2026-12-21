import java.util.*;

public class Q518Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int n = sc.nextInt();
        int[] coins = new int[n];
        for(int i = 0; i < n; i++){
            coins[i] = sc.nextInt();
        }

        System.out.println(change(amount , coins));
    }

    public static int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];
        for(int[] d : dp){
            Arrays.fill(d , -1);
        }
        int ans = solver(coins , amount, 0 , dp);
        return ans;
    }

    public static int solver(int[] coins ,int amount , int idx ,int[][] dp){
        if(amount == 0){
            return 1;
        }
        if(idx == coins.length){
            return 0;
        }

        if(dp[idx][amount] != -1){
            return dp[idx][amount];
        }

        int skip = solver(coins , amount , idx + 1 , dp);
        int take = 0;
        if(amount >= coins[idx]){
            take = solver(coins , amount - coins[idx] , idx , dp);
        }

        return dp[idx][amount] = take + skip;
    }
}
