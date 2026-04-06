class Solution {
    public int countleastperfectsquares(int idx,int r,int n,int[] memo) {
        if (n==0) {
            return 0;
        }
        if (n<0 || idx>r) {
            return Integer.MAX_VALUE-1;
        }
        int countWays=Integer.MAX_VALUE;
        if (memo[n]!=-1) {
            return memo[n];
        }
        for (int i=1;i<=r;i++) {
            int cnt=1+countleastperfectsquares(idx,r,n-i*i,memo);
            // int value=Integer.MAX_VALUE;
            // if (cnt!=Integer.MAX_VALUE) {
            //     value=value+1;
            // }
            countWays=Math.min(countWays,
                cnt
            );
        }
        memo[n]=countWays;
        return countWays;
    }
    public int numSquares(int n) {
        int r=(int)Math.sqrt(n);
        int[] memo=new int[1000000];
        Arrays.fill(memo,-1);
        return countleastperfectsquares(1,r,n,memo);
    }
}