class Solution {
    public int longestRisingScores(int[] scores) {
        int n = scores.length;
        int[] memo = new int[n];

        int result = 0;

        for (int i = 0; i < n; i++) {
            result = Math.max(result, dp(scores, memo, i));
        }

        return result;
    } 

    private int dp(int[] scores, int[] memo, int i) {
        if (memo[i] != 0) return memo[i];

        int best = 1;

        for (int j = 0; j < i; j++) {
            if (scores[j] < scores[i]) {
                best = Math.max(best, dp(scores, memo, j) + 1);
            }
        }

        return memo[i] = best;
    }
}
