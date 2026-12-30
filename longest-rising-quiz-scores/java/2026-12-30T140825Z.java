class Solution {

    int best = 0;
    
    public int longestRisingScores(int[] scores) {

        dfs(scores, Integer.MIN_VALUE, 0, 0);
        
        return best;
    }
    
    private void dfs(int[] scores, int max, int acc, int i) {
        if (i == scores.length) {
            best = Math.max(best, acc);
            return;
        }
        
        if (max < scores[i]) {
            dfs(scores, scores[i], acc + 1, i + 1);
        } else {
            dfs(scores, scores[i], 1, i + 1);
        }
        dfs(scores, max, acc, i + 1);
    }
}
