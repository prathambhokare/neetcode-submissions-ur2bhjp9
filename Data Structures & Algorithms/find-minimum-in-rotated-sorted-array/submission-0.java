class Solution {
    public int findMin(int[] nums) {
        int i=0;
        int j=nums.length-1;
        int ans=0;
        while (i<j) {
            int mid=(i+j)/2;
            if (nums[mid]>=nums[nums.length-1]) {
                i=mid+1;
            }
            else {
                j=mid;
            }
        }
        // System.out.println(i + " " + j);
        return Math.min(nums[i],nums[j]);
    }
}


//3,4,5,6,1,2

//1 2 3 4 5 6 7 8
