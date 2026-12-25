class Solution {
    public int maxSnackHaul(int[] snacks) {
        Integer[] cache = new Integer[snacks.length];

        return dp(snacks, cache, snacks.length - 1);
    }

    private int dp(int[] snacks, Integer[] cache, int i) {
        if (i < 0) return 0;
        if (cache[i] != null) return cache[i];

        return cache[i] = Math.max(snacks[i] + dp(snacks, cache, i - 2), dp(snacks, cache, i - 1));
    }
}
