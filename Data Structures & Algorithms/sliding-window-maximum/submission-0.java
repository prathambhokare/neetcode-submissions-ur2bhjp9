class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (j<k) {
            pq.add(nums[j]);
            j = j + 1;
        }
        while (j<nums.length) {
            int maxElement = pq.peek();
            pq.remove(nums[i]);
            result.add(maxElement);
            pq.add(nums[j]);
            i = i + 1;
            j = j + 1;
        }
        int maxElement = pq.peek();
        pq.remove(nums[i]);
        result.add(maxElement);
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
