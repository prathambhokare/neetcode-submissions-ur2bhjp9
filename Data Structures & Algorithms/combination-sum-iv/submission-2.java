class Solution {
    public int countCombination(int[] nums,int target,int[] memo) {

        if (target==0) {
            return 1;
        }
        if (target<0) {
            return 0;
        }
        if (memo[target]!=-1) return memo[target];
        int count=0;
        for (int i=0;i<nums.length;i++) {
            count=count+countCombination(nums,target-nums[i],memo);
        }
        memo[target]=count;
        return count;
    }
    public int combinationSum4(int[] nums, int target) {
        int[] memo=new int[1001];
        Arrays.fill(memo,-1);
        return countCombination(nums,target,memo);
    }
}
