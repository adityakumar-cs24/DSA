class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(nums, ans, curr, 0);
        return ans;
    }
    void solve(int[] arr, List<List<Integer>> ans, List<Integer> curr, int idx){
        if(idx == arr.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[idx]);
        solve(arr, ans, curr, idx + 1);
        curr.remove(curr.size() - 1);
        solve(arr, ans, curr, idx + 1);
    }
}