class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        solve(0, arr, k, n, curr, ans);
        return ans;
    }
    void solve(int idx, int[] arr, int k, int n, List<Integer> curr, List<List<Integer>> ans){
        if(n == 0 && curr.size() == k){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(idx == arr.length){
            return;
        }
        curr.add(arr[idx]);
        solve(idx + 1, arr, k, n - arr[idx], curr, ans);
        curr.remove(curr.size() - 1);
        solve(idx + 1, arr, k, n, curr, ans);
    }
}