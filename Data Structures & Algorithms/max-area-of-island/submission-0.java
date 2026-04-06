class Solution {
    public int solve(int x, int y, int[][] grid) {
        
        if (x < 0 || y < 0 || x >= grid.length || y >= grid[0].length) {
            return 0;
        }
        if (grid[x][y] == 0) return 0;
        grid[x][y] = 0;
        return 1 + (solve(x + 1, y, grid) +
        solve(x - 1, y, grid) +
        solve(x, y + 1, grid) +
       solve(x, y - 1, grid));
    }
    public int maxAreaOfIsland(int[][] grid) {
        
        int result = 0;
        for (int i=0;i<grid.length;i++) {
            for (int j=0;j<grid[0].length;j++) {
                if (grid[i][j] == 1) {
                    result = Math.max(result, solve(i, j, grid));
                }
            }
        }
        return result;
    }
}
