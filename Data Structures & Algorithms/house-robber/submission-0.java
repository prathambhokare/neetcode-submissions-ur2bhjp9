class Solution {
    
    int[] dp = new int[101];
    
    public Solution(){
        Arrays.fill(dp, -1);
    }
    //form1
    //maximum amount that thief can rob
    public int rec(int level, int[] nums) {
        if (level >= nums.length) return 0;

        if (dp[level]!=-1) return dp[level];
        return dp[level] = Math.max(rec(level + 1, nums),
        nums[level] + rec(level + 2, nums));
    }
    public int rob(int[] nums) {
        return rec(0, nums);
    }
}
