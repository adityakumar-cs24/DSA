class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int cand = 1;
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == cand) count++;
            max = Math.max(max, count);
            if(nums[i] != cand) count = 0;
        }
        return max;
    }
}