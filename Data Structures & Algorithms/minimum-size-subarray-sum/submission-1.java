class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j=0;
        int ans=Integer.MAX_VALUE;
        int sum=0;
        while (i<nums.length && j<nums.length) {
            sum=sum+nums[j];
            j=j+1;
            // if (sum>=target) {
            //    ans=Math.min(ans,(j-i+1));
            //    while (sum)
            // }
            while (i<nums.length && sum>=target) {
                sum=sum-nums[i];
                ans=Math.min(ans,(j-i));
                i=i+1;
            }
        }
        while (i<nums.length && sum>=target) {
            sum=sum-nums[i];
            ans=Math.min(ans,(j-i));
            i=i-1;
        }
        if (ans==Integer.MAX_VALUE) {
            return 0;
        }
        return ans;
    }
}