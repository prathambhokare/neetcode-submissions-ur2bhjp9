class Solution {
    int result = 0;

    public void debug(char[][] grid) {

        // System.out.println(
        //     "==================================="
        // );
        
        for (int i=0;i<grid.length;i++) {
            for (int j=0;j<grid[0].length;j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void solve(int x, int y, char[][] grid) {

        if (x < 0 || y < 0 || x >= grid.length || y >= grid[0].length) {
            return;
        }

        if (grid[x][y] == '0') return;
        grid[x][y] = '0';
        solve(x + 1, y, grid);
        solve(x - 1, y, grid);
        solve(x, y + 1, grid);
        solve(x, y - 1, grid);
    }

    public int numIslands(char[][] grid) {
        for (int i=0;i<grid.length;i++) {
            for (int j=0;j<grid[0].length;j++) {
               if (grid[i][j] == '1') {
                    solve(i, j, grid);
                    result = result + 1;
                    // debug(grid);
               }
            }
        }
        return result;
    }
}
