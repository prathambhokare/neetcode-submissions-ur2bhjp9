class Solution {
    public int robCost(int index,int[] nums,int[] memo) {
        if (index>=nums.length) {
            return 0;
        }
        if (memo[index]!=-1) {
            return memo[index];
        }
        return memo[index]=Math.max(
            //Choose Current House To Rob
            nums[index]+robCost(index+2,nums,memo),
            //Not choose Current House To Rob
            0+robCost(index+1,nums,memo)
        );
    }
    public int rob(int[] nums) {
        int[] memo=new int[nums.length+1];
        Arrays.fill(memo,-1);
        return robCost(0,nums,memo); 
    }
}
