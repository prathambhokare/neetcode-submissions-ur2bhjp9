class Solution {

    public boolean check(int level, String word, String s) {

        if ((level + word.length()) > s.length()) return false;
        String prefix = s.substring(level, level + word.length());
        if (prefix.equals(word)) return true;
        return false;
    }
    public boolean rec(int level, String s, List<String> wordDict, String takenWords, Boolean[] dp) {

        if (takenWords.equals(s)) return true;
        if (level > s.length()) return false;

        if (dp[level]!=null) return dp[level];

        boolean result = false;
        for (String word : wordDict) {
            if (check(level, word, s)) {
                result = result | rec(level + word.length(), s, wordDict, takenWords + word, dp);
            }
        }
        return dp[level] = result;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[10001];
        return rec(0, s, wordDict, "", dp);
    }
}
