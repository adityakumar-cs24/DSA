class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int zero = 0;
        int one = 0;
        int two = 0;
        for(int num : nums){
            if(num == 0) zero++;
            else if(num == 1) one++;
            else two++;
        }
        int idx = 0;
        while(zero > 0){
            nums[idx] = 0;
            zero--;
            idx++;
        }
        while(one > 0){
            nums[idx] = 1;
            one--;
            idx++;
        }
        while(two > 0){
            nums[idx] = 2;
            two--;
            idx++;
        }
    }
}