class Solution {

    int[] dp = new int[38];
    public Solution() {
        Arrays.fill(dp, -1);
    }
    public int rec(int level) {

        if (level == 0) return 0;
        if (level == 1 || level == 2) return 1;

        if (dp[level]!=-1) return dp[level];

        return dp[level]= rec(level-1) + rec(level-2) + rec(level-3);
    }
    public int tribonacci(int n) {
        
        return rec(n);
    }
}