class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(0, candidates, ans, curr, target);
        return ans;
    }
    void solve(int idx, int[] arr, List<List<Integer>> ans, List<Integer> curr, int target){
        if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(idx == arr.length){
            return;
        }
        if(arr[idx] <= target){
            curr.add(arr[idx]);
            solve(idx, arr, ans, curr, target - arr[idx]);
            curr.remove(curr.size() - 1);
        }
        solve(idx + 1, arr, ans, curr, target);
    }
}