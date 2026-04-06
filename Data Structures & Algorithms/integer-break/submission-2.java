class Solution {
    public int maximumproduct(int n,int no,int[] memo) {

        if (n==no) {
            return 1;
        }
        if (n>no) {
            return 0;
        }
        if (memo[n]!=-1) {
            return memo[n];
        }
        int maxproduct=0;
        for (int i=1;i<no;i++) {
            maxproduct=Math.max(
                maxproduct,
                i*maximumproduct(n+i,no,memo));
        }
        memo[n]=maxproduct;
        return maxproduct;
    }
    public int integerBreak(int n) {
        int[] memo=new int[n+1];
        Arrays.fill(memo,-1);
       return maximumproduct(0,n,memo);
    }
}