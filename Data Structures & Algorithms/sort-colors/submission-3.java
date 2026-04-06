class Solution {
    public void swap(int[] nums,int s,int e) {
        int val=nums[s];
        nums[s]=nums[e];
        nums[e]=val;
    }
    public void sortColors(int[] nums) {
       int s=0;
       int m=0;
       int e=nums.length-1;
       while (m<=e) {
        if (nums[m]==1) {
            m=m+1;
        }
        else if (nums[m]==0) {
            swap(nums,m,s);
            m=m+1;
            s=s+1;
        }
        else if (nums[m]==2) {
            swap(nums,m,e);
            e=e-1;
        }
       }
    }
}