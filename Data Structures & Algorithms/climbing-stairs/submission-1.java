class Solution {

    int[] dp = new int[100];

    public Solution() {
        Arrays.fill(dp, -1);
    }

    public int climbStairs(int n) {

        if (n==0) return dp[0] = 1;
        if (n<0) return 0;

        if (dp[n]!=-1) return dp[n];
        
        return dp[n] = climbStairs(n-1) + climbStairs(n-2);
    }
}
