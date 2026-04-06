class Solution {

    
    int[] dp = new int[1001];

    public Solution() {
        Arrays.fill(dp, -1);
    }

    public int rec(int level, int[] cost) {

        if (level < 0) return 0;

        if (dp[level]!=-1) return dp[level];

        return dp[level] = cost[level] + Math.min(rec(level - 1, cost), rec(level - 2, cost));
    }

    public int minCostClimbingStairs(int[] cost) {

        return Math.min(rec(cost.length-1, cost), 
        rec(cost.length-2, cost));
    }
}
