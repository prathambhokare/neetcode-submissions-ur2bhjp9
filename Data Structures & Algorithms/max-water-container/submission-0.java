class Solution {
    public int maxArea(int[] heights) {
        
        int result = 0;
        int i = 0;
        int j = heights.length - 1;
        while (i<j) {
            result = Math.max(result, (j-i)*Math.min(heights[i], heights[j]));
            if (heights[i] <= heights[j]) {
                i = i + 1;
            }
            else {
                j = j - 1;
            }
        }
        return result;
    }
}
