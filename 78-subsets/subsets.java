class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(0, nums, ans, curr);
        return ans;
    }
    void solve(int idx, int[] nums, List<List<Integer>> ans, List<Integer> curr){
        if(idx == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        solve(idx + 1, nums, ans, curr);
        curr.remove(curr.size() - 1);
        solve(idx + 1, nums, ans, curr);
    }
}