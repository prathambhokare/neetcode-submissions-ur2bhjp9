class Solution {
    
  //maximum amount thief can have at given level
    public int rec(int level, int end, int[] nums, int[] dp) {

        if (level > end) return 0;

        if (dp[level]!=-1) return dp[level];

        int take = nums[level] + rec(level+2, end, nums, dp);
        int skip = rec(level+1, end, nums, dp);
        return dp[level] = Math.max(take, skip);
    }
    
    public int rob(int[] nums) {
        
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);
        int[] dp = new int[101];
        Arrays.fill(dp, -1);
        int case1 = rec(0, nums.length-2, nums, dp);
        Arrays.fill(dp, -1);
        int case2 = rec(1, nums.length-1, nums, dp);

        return Math.max(case1, case2);
    }
}
