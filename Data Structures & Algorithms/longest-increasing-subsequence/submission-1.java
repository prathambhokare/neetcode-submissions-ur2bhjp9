class Solution {
    public int lengthOfLIS(int[] nums) {
        
        int result = 0;
        int[] ans = new int[nums.length];
        Arrays.fill(ans, 0);
        for (int level = 0;level < nums.length;level++) {
            int k = level;
            while (k>=0) {
                if (nums[level]>nums[k]) {
                    ans[level] = Math.max(ans[level], ans[k]);
                }
                k = k - 1;
            }
            ans[level] = ans[level] + 1;
        }
        for (int i=0;i<ans.length;i++) {
           result = Math.max(result, ans[i]); 
        }
        return result;
    }
}
