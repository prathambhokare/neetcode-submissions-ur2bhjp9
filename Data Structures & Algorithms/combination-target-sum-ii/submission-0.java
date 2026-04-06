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
		solve(sIndex + 1, nums, target, calculatedResult, result,  ans);
		calculatedResult = calculatedResult - nums[sIndex];
		ans.remove(ans.size()-1);
		while ((sIndex < nums.length-1) && nums[sIndex] == nums[sIndex + 1]) {
			sIndex ++;
		}
		solve(sIndex + 1, nums, target, calculatedResult, result, ans);
	}

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

		Arrays.sort(candidates);
		List<List<Integer>> result = new ArrayList<>();
		List<Integer> ans = new ArrayList<>();
		solve(0, candidates, target, 0, result, ans);      
		return result;  
    }
}
