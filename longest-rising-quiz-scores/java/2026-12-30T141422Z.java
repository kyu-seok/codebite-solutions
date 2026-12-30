class Solution {

    private int[] memo;

    public int longestRisingScores(int[] scores) {
        memo = new int[scores.length];
        int best = 0;
        for (int i = 0; i < scores.length; i++) {
            best = Math.max(best, dfs(scores, i));
        }
        return best;
    }
    
    private int dfs(int[] scores, int i) {
        if (memo[i] != 0) {
            return memo[i];
        }
        
        int result = 1; // scores[i] by itself
        for (int j = 0; j < i; j++) {
            if (scores[j] < scores[i]) {
                result = Math.max(result, dfs(scores, j) + 1);
            }
        }
        
        return memo[i] = result;
    }
}
