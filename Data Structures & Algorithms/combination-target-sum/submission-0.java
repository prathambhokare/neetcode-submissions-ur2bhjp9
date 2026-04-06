class Solution {
	public void solve(int sIndex, int[] nums, int target, int calculatedResult, List<List<Integer>> result, List<Integer> ans) {

		if (calculatedResult == target) {
			//debug(ans);
			result.add(new ArrayList<>(ans));
			return;
		}

		if (calculatedResult > target || sIndex >=nums.length) {
			return;
		}

        calculatedResult = calculatedResult + nums[sIndex];
		ans.add(nums[sIndex]);
		solve(sIndex, nums, target, calculatedResult, result,  ans);
		calculatedResult = calculatedResult - nums[sIndex];
		ans.remove(ans.size()-1);
		solve(sIndex + 1, nums, target, calculatedResult, result, ans);
	}

    public List<List<Integer>> combinationSum(int[] nums, int target) {

		List<List<Integer>> result = new ArrayList<>();
		List<Integer> ans = new ArrayList<>();
		solve(0, nums, target, 0, result, ans);      
		return result;  
    }
}
