class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0;
        int n = nums.length;
        int left = 0;
        int count = 0;
        int prd = 1;
        for(int right = 0; right < n; right++){
            prd *= nums[right];
            while(prd >= k){
                prd /= nums[left];
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}