class Solution {
    public int uniquePaths(int m, int n) {
        int[][] uniquepath=new int[m][n];
        for (int i=0;i<m;i++) {
            for (int j=0;j<n;j++) {
                if (i==0 || j==0) {
                    uniquepath[i][j]=1;
                }
                else {
                    uniquepath[i][j]=uniquepath[i-1][j] +
                    uniquepath[i][j-1];
                }
            }
        }
        return uniquepath[m-1][n-1];
    }
}


//    1 2 3 
// 1  1 1 1
// 2  1 2 3
// 3  1 3 6

//   1 2 3 4 5 6
// 1 1 1 1 1 1 1
// 2 1 2 3 4 5 6
// 3 1 3 6 10 15 21