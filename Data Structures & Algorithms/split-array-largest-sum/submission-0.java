class Solution {
    public boolean canSplit(int[] nums,int k,int mid) {
        int subarray=1;
        int currsum=0;
        for (int i=0;i<nums.length;i++) {
            currsum=currsum+nums[i];
            if (currsum>mid) {
                subarray=subarray+1;
                if (subarray>k) {
                    return false;
                }
                currsum=nums[i];
            }
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        int i=0;
        int j=0;
        int ans=0;
        for (int num : nums) {
            i=Math.max(i,num);
            j=j+num;
        }
        ans=j;
        while (i<=j) {
            int mid=i+(j-i)/2;
            if (canSplit(nums,k,mid)) {
                ans=mid;
                j=mid-1;
            }
            else {
                i=mid+1;
            }
        }
        return ans;
    }
}