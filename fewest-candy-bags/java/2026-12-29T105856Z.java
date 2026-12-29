class Solution {
    public int fewestBags(int[] bagSizes, int quota) {
        Integer[] memo = new Integer[quota + 1];

        int result = dp(bagSizes, memo, quota);

        return (result == Integer.MAX_VALUE) ? -1 : result;
    }

    private int dp(int[] bagSizes, Integer[] memo, int quota) {
        if (quota == 0) return 0;
        if (quota < 0) return Integer.MAX_VALUE;
        if (memo[quota] != null) return memo[quota];

        int best = Integer.MAX_VALUE;

        for (int i = 0; i < bagSizes.length; i++) {
            int take = dp(bagSizes, memo, quota - bagSizes[i]);

            if (take != Integer.MAX_VALUE) {
                best = Math.min(best, take + 1);
            }
        }
        
        return memo[quota] = best;
    }
}
