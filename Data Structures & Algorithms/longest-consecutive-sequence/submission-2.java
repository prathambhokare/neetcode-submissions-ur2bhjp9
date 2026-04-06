class Solution {
    public int longestConsecutive(int[] nums) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i=0;i<nums.length;i++) {
            if (!pq.contains(nums[i])) pq.add(nums[i]);
        }
        if (nums.length == 0) return 0;
        int result = 1;
        int lastElement = nums.length > 0 ? pq.peek()-2 : 1;
        int curlen = 1;
        while (!pq.isEmpty()) {
            int value = pq.poll();
            if ((value-1) == lastElement) {
                curlen = curlen + 1;
            }
            else {
                curlen = 1;
            }
            lastElement = value;
            result = Math.max(result, curlen);
        }
        return result; 
    }
}
