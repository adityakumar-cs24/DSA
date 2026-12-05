
class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];

        for(int[] row : dp){
            Arrays.fill(row, -1);
        }

        return solve(coins, amount, 0, dp);
    }

    int solve(int[] coins, int amount, int idx, int[][] dp){

        if(amount == 0) return 1;

        if(idx == coins.length) return 0;

        if(dp[idx][amount] != -1){
            return dp[idx][amount];
        }

        int take = 0;
        if(coins[idx] <= amount){
            take = solve(coins, amount - coins[idx], idx, dp);
        }

        int notTake = solve(coins, amount, idx + 1, dp);

        return dp[idx][amount] = take + notTake;
    }
}
