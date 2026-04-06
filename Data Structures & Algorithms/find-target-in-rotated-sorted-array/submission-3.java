class Solution {
    public int search(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        int ans=-1;
        if (nums.length==2) {
            if (nums[0]==target) {
                return 0;
            }
            else if (nums[1]==target) {
                return 1;
            }
            return ans;
        }
        while (i<=j) {
            int mid=(i+j)/2;
            if (nums[mid]==target) {
                ans=mid;
                return mid;
            }
            if (nums[i]<=nums[mid]) {
                if (nums[i]<=target && target<nums[mid]) {
                    j=mid-1;
                }
                else {
                    i=mid+1;
                }
            }
            else if (nums[i]>nums[j]) {
                if (nums[mid]<target && target<=nums[j]) {
                    i=mid+1;
                }
                else {
                    j=mid-1;
                }
            }
        }
        // System.out.println(mid);
        return ans; 
    }
}