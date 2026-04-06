class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for (int i=0;i<nums.length;i++) {
            sum=sum+nums[i];
        }
        if (sum%2!=0) {
            return false;
        }
        boolean[][] subsetsum=new boolean[nums.length+1][sum+1];
        for (int i=0;i<=nums.length;i++) {
            for (int j=0;j<=sum;j++) {
                if (i==0 && j!=0) {
                    subsetsum[i][j]=false;
                }
                else if (j==0) {
                    subsetsum[i][j]=true;
                }
                else {
                    subsetsum[i][j]=subsetsum[i][j]|subsetsum[i-1][j];
                    if ((j-nums[i-1])>=0) {
                        subsetsum[i][j]=subsetsum[i][j]|subsetsum[i-1][j-nums[i-1]];
                    }
                }
            }
        }
        return subsetsum[nums.length][sum/2];
    }
}


// 1 + 2 + 3 + 4 => total_sum => 10


//    0    1 2 3 4 5 6
// 0  true false false false false false false
// 1  true
// 2  true
// 3  true
// 4  true

// dp[i][j] => is it possible to make sum of 3 using first three digit

// dp[idx][sum]=dp[idx-1][sum]|dp[idx-1][sum-num[idx]];