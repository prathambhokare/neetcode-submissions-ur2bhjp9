class Solution {

	public void solve(int sIndex, int[] nums, List<Integer> ans, List<List<Integer>> result) {
     
	    if (sIndex == nums.length) {
			result.add(new ArrayList<>(ans));
			//debug(ans);
			return;
		}

        ans.add(nums[sIndex]);
		solve(sIndex + 1, nums, ans, result);
		ans.remove(ans.size()-1);
		solve(sIndex + 1, nums, ans, result);
		return;
	}

    public List<List<Integer>> subsets(int[] nums) {

		List<List<Integer>> result = new ArrayList<>();
		List<Integer> ans = new ArrayList<>();
	    solve(0, nums, ans, result);  
		return result;
    }
}
