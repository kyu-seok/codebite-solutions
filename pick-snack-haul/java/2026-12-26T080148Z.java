class Solution {
    public int maxSnackHaul(int[] snacks) {
        int n = snacks.length;

        Integer[] cache = new Integer[n];
        
        return dp(snacks, cache, n - 1);
    }

    private int dp(int[] snacks, Integer[] cache, int i) {
        if (i < 0) return 0;
        if (cache[i] != null) return cache[i];

        return cache[i] = Math.max(snacks[i] + dp(snacks, cache, i - 2), dp(snacks, cache, i - 1));
    }
}
