class Solution {
    public int longestRisingScores(int[] scores) {
        int[] memo = new int[scores.length];
        int best = 0;

        for (int i = 0; i < scores.length; i++) {
            best = Math.max(best, dp(scores, memo, i));
        }

        return best;
    }

    private int dp(int[] scores, int[] memo, int i) {
        if (memo[i] != 0) return memo[i];

        int best = 1;

        for (int j = 0; j < i; j++) {
            if (scores[j] < scores[i]) {
                best = Math.max(best, 1 + memo[j]);
            }
        }

        return memo[i] = best;
    }
}
