class Solution {
    public int countWay(int start,int n,int[] memo) {
        if (start==n) {
            return 1;
        }
        if (start>n) {
            return 0;
        }
        if (memo[start]!=-1) {
            return memo[start];
        }
        return memo[start]=countWay(start+1,n,memo)+countWay(start+2,n,memo);
    }
    public int climbStairs(int n) {
       int[] memo=new int[n+1];
       Arrays.fill(memo,-1);
       return countWay(0,n,memo); 
    }
}
