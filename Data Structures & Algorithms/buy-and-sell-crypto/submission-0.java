class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;
        int[] maxSellingDay = new int[prices.length];
        maxSellingDay[prices.length-1] = 0;
        for (int i = maxSellingDay.length - 2; i>=0 ; i--) {
            maxSellingDay[i] = Math.max(prices[i+1], maxSellingDay[i+1]);
        }
        for (int i = 0; i < maxSellingDay.length; i ++) {
           maxProfit = Math.max(maxProfit, maxSellingDay[i] - prices[i]);
        }
        if (maxProfit < 0) return 0;
        return maxProfit;
    }
}
