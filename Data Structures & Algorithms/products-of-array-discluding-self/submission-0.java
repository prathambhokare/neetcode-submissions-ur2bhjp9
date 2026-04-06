class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefixMul = new int[nums.length];
        int[] suffixMul = new int[nums.length];
        int[] result = new int[nums.length];
        for (int i=0;i<nums.length;i++) {
            prefixMul[i] = nums[i] * (i==0?1:prefixMul[i-1]);
        }
        for (int i=nums.length-1;i>=0;i--) {
            suffixMul[i] = nums[i] * (i==nums.length-1?1:suffixMul[i+1]);
        }
        for (int i=0;i<result.length;i++) {
            int prefixVal = (i==0?1:prefixMul[i-1]);
            int suffixVal = (i==result.length-1?1:suffixMul[i+1]);
            // System.out.println(prefixVal + " " + suffixVal);
            result[i] = prefixVal * suffixVal;
        }
        return result;
    }
}  
