class Solution {
    public boolean canSplitMessage(String message, List<String> words) {
        Set<String> set = new HashSet<>(words);
        Boolean[] memo = new Boolean[message.length()];

        return dp(message, set, memo, 0);
    }

    private boolean dp(String message, Set<String> set, Boolean[] memo, int i) {
        if (i == message.length()) return true;
        if (memo[i] != null) return memo[i];

        for (int j = i + 1; j <= message.length(); j++) {
            if (set.contains(message.substring(i, j))) {
                if (dp(message, set, memo, j)) {
                    return true;
                }
            }
        }

        return memo[i] = false;
    }
}
