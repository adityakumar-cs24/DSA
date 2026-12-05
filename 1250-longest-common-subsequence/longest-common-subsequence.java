class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int firstLen = text1.length();
        int secondLen = text2.length();
        int[][] dp = new int[firstLen][secondLen];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return solve(0, 0, text1, text2, dp);
    }
    int solve(int firstIdx, int secondIdx, String text1, String text2, int[][] dp){
        int firstLen = text1.length();
        int secondLen = text2.length();

        if(firstIdx == firstLen || secondIdx == secondLen){
            return 0;
        }
        if(dp[firstIdx][secondIdx] != -1){
            return dp[firstIdx][secondIdx];
        }
        if(text1.charAt(firstIdx) == text2.charAt(secondIdx)){
            dp[firstIdx][secondIdx] = 1 + solve(firstIdx + 1, secondIdx + 1, text1, text2, dp);
            return dp[firstIdx][secondIdx];
        }
        int skipFirst = solve(firstIdx + 1, secondIdx, text1, text2, dp);
        int skipSecond = solve(firstIdx, secondIdx + 1, text1, text2, dp);

        dp[firstIdx][secondIdx] = Math.max(skipFirst, skipSecond);
        return dp[firstIdx][secondIdx];
    }
}