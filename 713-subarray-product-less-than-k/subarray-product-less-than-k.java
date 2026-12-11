class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        for(int i = 0; i < n; i++){
            long prd = 1;
            for(int j = i; j < n; j++){
                prd *= nums[j];
                if(prd < k){
                    count++;
                }
                else{
                    break;
                }
            }
        }
        return count;
    }
}