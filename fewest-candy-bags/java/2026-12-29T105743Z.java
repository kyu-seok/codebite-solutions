class Solution {
    public int fewestBags(int[] bagSizes, int quota) {
        Integer[] memo = new Integer[quota + 1];

        int result = dp(bagSizes, memo, bagSizes.length - 1, quota);

        // System.out.println(Arrays.toString(memo));

        return (result == Integer.MAX_VALUE) ? -1 : result;
    }

    private int dp(int[] bagSizes, Integer[] memo, int i, int quota) {
        if (quota == 0) return 0;
        if (quota < 0 || i < 0) return Integer.MAX_VALUE;
        if (memo[quota] != null) return memo[quota];

        int best = Integer.MAX_VALUE;

        for (int j = i; j >= 0; j--) {
            int take = dp(bagSizes, memo, j, quota - bagSizes[j]);

            if (take != Integer.MAX_VALUE) {
                best = Math.min(best, take + 1);
            }
        }
        
        return memo[quota] = best;
    }
}
