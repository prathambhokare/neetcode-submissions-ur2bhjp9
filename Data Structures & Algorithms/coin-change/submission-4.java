class Solution {
    
    public boolean check(int level, int coin, int amount) {
        boolean ans = false;
        if ((amount-coin)>=0) ans = true;
        return ans;
    }
    //minimum number of coins denomation of 1, 5 required 
    //to make amount at level
    public int rec(int level, int[] coins, int amount, int[] dp) {

        // if (level == coins.length) {
        //     if (amount == 0) {
        //         return 0;
        //     }
        //     return Integer.MAX_VALUE-1;
        // }

        if (amount == 0) return 0;
        if (amount<0) return Integer.MAX_VALUE;
        // if (level > coins.length) return Integer.MAX_VALUE;

        if (dp[amount]!=-1) return dp[amount];

        int minCoins = Integer.MAX_VALUE;
        for (int coin=0;coin<coins.length;coin++) {
            if (check(level, coins[coin], amount)) {
                int res = rec(level + 1, coins, amount-coins[coin], dp);
                if (res != Integer.MAX_VALUE) {
                    minCoins = Math.min(minCoins, 1 + res);
                }
                // minCoins = Math.min(minCoins, 1 + rec(level + 1, coins, amount - coins[coin], dp));
            }
        }
        return dp[amount] = minCoins;
    }
    
    public int coinChange(int[] coins, int amount) {
        
        int[] dp = new int[10001];
        Arrays.fill(dp, -1);
        int ans = rec(0, coins, amount, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
