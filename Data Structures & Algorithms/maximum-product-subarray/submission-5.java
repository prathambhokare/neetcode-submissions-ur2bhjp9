class Solution {

    public int maxProduct(int[] nums) {

        int result = Integer.MIN_VALUE;
        int countNegative = 0;
        int countZero = 0;
        int[] prefixProduct = new int[nums.length];
        int[] postfixProduct = new int[nums.length];
        Arrays.fill(prefixProduct, 0);
        Arrays.fill(postfixProduct, 0);
        if (nums.length == 1) return nums[nums.length-1];
        for (int i=0;i<nums.length;i++) {
            if (nums[i] == 0) countZero = countZero + 1;
            if (nums[i] < 0) countNegative = countNegative + 1;
            prefixProduct[i] = i == 0 ? nums[i] : (nums[i]==0 ? 0 : nums[i]*(prefixProduct[i - 1] == 0 ? 1 : prefixProduct[i - 1]));
//            System.out.println(nums.length - i - 1);
            postfixProduct[nums.length - i - 1] =  i == 0 ? (nums[nums.length - i - 1] == 0 ? 0 : nums[nums.length - i - 1]) : nums[nums.length - i - 1] * 
            (postfixProduct[(nums.length - i - 1) + 1] == 0 ? 1 : postfixProduct[(nums.length - i - 1) + 1]);
        }
        // System.out.println(countNegative + " " + countZero);
        if (countNegative%2==0 && countNegative==0 && countZero==0) {
            System.out.println("True Here");
            return prefixProduct[prefixProduct.length-1];
        }
//        for (Integer num : prefixProduct) {
//            System.out.print(num + " ");
//        }
//        System.out.println();
//        for (Integer num : postfixProduct) {
//            System.out.print(num + " ");
//        }
        for (int i=0;i<nums.length;i++) {
            if (nums[i] == 0 || nums[i] < 0) {
                int leftProduct = i > 0 ? prefixProduct[i - 1] : Integer.MIN_VALUE;
                int rightProduct = i < nums.length - 1 ? postfixProduct[i + 1] : Integer.MIN_VALUE;
                int maxValue = Math.max(leftProduct, rightProduct);
//                int case1 = nums[i] * (i>0?leftProduct:1);
//                int case2 = nums[i] * (i<nums.length-1?rightProduct:1);
                result = Math.max(result,Math.max(maxValue, Math.max(nums[i] * leftProduct, nums[i] * rightProduct)));
            }
        }
        return result;
    }
}
