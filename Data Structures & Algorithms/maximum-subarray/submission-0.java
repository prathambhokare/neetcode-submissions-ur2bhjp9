class Solution {
    public int maxSubArray(int[] nums) {
    //    2,-3,4,-2,2,1,-1,4 

    //    -1 + 4 = > 3
         
        //  -1 + 4 => 3 - 2 => 1

        //   4 
        //   4 - 2 => 2 + 2 + 1 => 5 - 1 => 4 + 4 => 8
        //   //as soon 

        //    2,-3,4,-2,2,1,-8,-1,4 
        // -1 
        // 4 => 3
        // 4 - 2 => 2 + 2 => 4 + 1 => 5 => 
        // 5 - 8 => -3
        // -3 - 1 => -4 
        // if number goes below 
        int maxsum=Integer.MIN_VALUE;
        int sum=0;
        for (int i=0;i<nums.length;i++) {
            if (sum<0) {
                sum=nums[i];
            }
            else {
                sum=sum+nums[i];
            }
            System.out.println(sum);
            maxsum=Math.max(maxsum,sum);
        }
        return maxsum;
    }
}
