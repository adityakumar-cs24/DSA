class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return Math.min(min(cost, 0, dp), min(cost, 1, dp));
    }
    int min(int[] cost, int i, int[] dp){
        if(i >= cost.length) return 0;
        if(dp[i] != -1) return dp[i];
        dp[i] = cost[i] + Math.min(min(cost, i + 1, dp), min(cost, i + 2, dp));
        return dp[i];
    }
}