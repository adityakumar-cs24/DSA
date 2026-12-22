class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        int ans = 0;

        for(int i = 25; i >= 0; i--) {
            if(freq[i] > 0) {
                distinct++;

                if(distinct > k) {
                    ans += freq[i];
                }
            }
        }

        return ans;
    }
}