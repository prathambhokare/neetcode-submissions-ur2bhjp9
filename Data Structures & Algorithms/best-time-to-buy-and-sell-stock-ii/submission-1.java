class Solution {
    public int maxprofit(int idx,int[] prices,int[] memo) {

        int profit=0;
        if (memo[idx]!=-1) {
            return memo[idx];
        }
        for (int i=idx+1;i<prices.length;i++) {
            //buy at day idx
            //sell at rest days
            profit=Math.max(profit,(prices[i]-prices[idx])+maxprofit(i,prices,memo));
        }
        if ((idx+1)<prices.length) {
            profit=Math.max(profit,maxprofit(idx+1,prices,memo));
        }
        memo[idx]=profit;
        return profit;
    } 
    public int maxProfit(int[] prices) {
        int[] memo=new int[prices.length+1];
        Arrays.fill(memo,-1);
        return maxprofit(0,prices,memo);
    }
}