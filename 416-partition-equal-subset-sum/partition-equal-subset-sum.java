class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        if(sum % 2 != 0){
            return false;
        }
        int target = sum / 2;
        int n = nums.length;
        int[][] dp = new int[n][target + 1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return solve(nums, target, n - 1, dp);
    }
    boolean solve(int[] arr, int target, int idx, int[][] dp){
        if(target == 0){
            return true;
        }
        if(idx == 0){
            return arr[0] == target;
        }
        if(dp[idx][target] != -1){
            return dp[idx][target] == 1;
        }
        boolean notTake = solve(arr, target, idx - 1, dp);
        boolean take = false;
        if(arr[idx] <= target){
            take = solve(arr, target - arr[idx], idx - 1, dp);
        }
        dp[idx][target] = notTake || take ? 1 : 0;
        return dp[idx][target] == 1;
    }
}