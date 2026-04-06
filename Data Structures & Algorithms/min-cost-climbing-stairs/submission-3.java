class Solution {
    public int minCost(int start,int n,int[] cost,int[] memo) {
        if (start==cost.length) {
            return 0;
        }
        if (start>cost.length) {
            return Integer.MAX_VALUE;
        }
        if (memo[start]!=-1) {
            return memo[start];
        }
        return memo[start]=cost[start] + Math.min(
            minCost(start+1,n,cost,memo),
            minCost(start+2,n,cost,memo)
        );
    }
    public int minCostClimbingStairs(int[] cost) {
        int[] memo=new int[cost.length];
        Arrays.fill(memo,-1);
        return Math.min(
            minCost(0,cost.length,cost,memo),
            minCost(1,cost.length,cost,memo)
        );
    }
}
