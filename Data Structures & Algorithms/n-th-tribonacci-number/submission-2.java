class Solution {
    public int tribonaccinumber(int n,int[] memo) {
        if (n==0) {
            return 0;
        }
        if (n==1) {
            return 1;
        }
        if (n==2) {
            return 1;
        }
        if (memo[n]!=-1) {
            return memo[n];
        }
        return memo[n]=tribonaccinumber(n-1,memo)+tribonaccinumber(n-2,memo)+tribonaccinumber(n-3,memo);
    }
    public int tribonacci(int n) {
        int[] memo=new int[n+1];
        Arrays.fill(memo,-1);
        return tribonaccinumber(n,memo);
    }
}