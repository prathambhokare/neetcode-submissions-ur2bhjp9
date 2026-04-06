class Solution {
    public void solve(int sIndex, int[] nums, List<List<Integer>> result) {

        if (sIndex == nums.length) {
			List<Integer> ans = new ArrayList<>();
			for (int num : nums) {
				ans.add(num);
			}
			result.add(ans);
			return;
		}
		for (int i = sIndex;i<nums.length;i++) {
			
			int valAtIth = nums[i];
			nums[i] = nums[sIndex];
			nums[sIndex] = valAtIth;
			solve(sIndex + 1, nums, result);
			nums[sIndex] = nums[i];
			nums[i] = valAtIth;
		}
		return;
	}

	public List<List<Integer>> permute(int[] nums) {

		List<List<Integer>> result = new ArrayList<>();
		solve(0, nums, result);
		return result;
    }
}
