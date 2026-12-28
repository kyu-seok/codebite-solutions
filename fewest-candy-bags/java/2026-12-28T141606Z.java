class Solution {
    public int fewestBags(int[] bagSizes, int quota) {
        Integer[] memo = new Integer[quota + 1];

        int result = dp(bagSizes, memo, quota);

        return (result == Integer.MAX_VALUE) ? -1 : result;
    }

    private int dp(int[] bagSizes, Integer[] memo, int rem) {
        if (rem == 0) return 0;
        if (rem < 0) return Integer.MAX_VALUE;

        if (memo[rem] != null) return memo[rem];
        
        int best = Integer.MAX_VALUE;

        for (int size : bagSizes) {
            int take = dp(bagSizes, memo, rem - size);

            if (take != Integer.MAX_VALUE) {
                best = Math.min(best, take + 1);
            }
        }

        return memo[rem] = best;
    }
}
