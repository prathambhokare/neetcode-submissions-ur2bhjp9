class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] result = new int[k];
        // int[] count = new int[nums.length+1];
        List<Integer> count[] = new ArrayList[nums.length+1]; 
        for (int i=0;i<nums.length+1;i++) {
            count[i] = new ArrayList<>();
        }
        Map<Integer, Integer> mp = new HashMap<>();
        for (int num : nums) {
            mp.putIfAbsent(num, 0);
            mp.put(num, mp.get(num)+1);
        }
        for (Integer key : mp.keySet()) {
            count[mp.get(key)].add(key);
        }
        int index = 0;
        for (int i=nums.length;i>=0;i--) {
            List<Integer> numsValues = count[i];
            for (int num : numsValues) {
                result[index] = num;
                index ++ ;
                if (index == k) return result;
            }
        }
        return result;
    } 
}
