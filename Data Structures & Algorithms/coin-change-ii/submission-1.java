class Solution {
    public String generateKey(int idx,int amount) {
        return idx+"|"+amount;
    }
    public int combination(int idx,int amount,int[] coins,
    Map<String,Integer> memo) {
        if (amount==0) {
            return 1;
        }
        if (amount<0) {
            return 0;
        }
        if (idx>=coins.length) {
            return 0;
        }
        if (memo.containsKey(generateKey(idx,amount))) {
            return memo.get(generateKey(idx,amount));
        }
        int ans=0;
        // for (int i=idx;i<coins.length;i++) {
        //     ans=ans+combination(idx,amount-coins[i],coins);
        // }
        ans=ans+combination(idx,amount-coins[idx],coins,memo);
        ans=ans+combination(idx+1,amount,coins,memo);
        memo.put(generateKey(idx,amount),ans);
        return ans;
    }
    public int change(int amount, int[] coins) {
        Map<String,Integer> memo=new HashMap<>();
        return combination(0,amount,coins,memo);
    }
}
