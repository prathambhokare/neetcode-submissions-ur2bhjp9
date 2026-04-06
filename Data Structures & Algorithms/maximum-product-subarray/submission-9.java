class Solution {
    public int maxProduct(int[] nums) {
       int ans=nums[0];
       int leftProduct=0;
       int rightProduct=0;
       int n=nums.length-1;
       for (int i=0;i<nums.length;i++) {
        leftProduct=nums[i]*(leftProduct==0?1:leftProduct);
        rightProduct=nums[n]*(rightProduct==0?1:rightProduct);
        ans=Math.max(ans,Math.max(leftProduct,rightProduct));
        n=n-1;
       }
       return ans;
    }
}
