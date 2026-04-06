class Solution {
    public void swap(int[] nums,int i, int j) {
        int val=nums[j];
        nums[j]=nums[i];
        nums[i]=val;
    }
    public void sortColors(int[] nums) {
        int start=0;
        int middle=0;
        int end=nums.length-1;
        while (middle<=end) {
            int ans=nums[middle];
            if (ans==0) {
                swap(nums,start,middle);
                start=start+1;
                middle=middle+1;
            }
            else if (ans==1) {
                middle=middle+1;
            }
            else if (ans==2) {
                swap(nums,end,middle);
                end=end-1;
            }
        }
    }
}