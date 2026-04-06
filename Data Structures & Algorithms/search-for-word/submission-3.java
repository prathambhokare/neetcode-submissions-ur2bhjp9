class Solution {
public boolean solve(int x, int y, int sIndex, char[][] board, String word, boolean[][] visited) {
    if (x < 0 || y < 0 || x >= board.length || y >= board[0].length || visited[x][y]) {
        return false;
    }

    if (board[x][y] != word.charAt(sIndex)) {
        return false;
    }

    if (sIndex == word.length() - 1) {
        return true;
    }

    visited[x][y] = true;

    boolean result =
        solve(x + 1, y, sIndex + 1, board, word, visited) ||
        solve(x - 1, y, sIndex + 1, board, word, visited) ||
        solve(x, y + 1, sIndex + 1, board, word, visited) ||
        solve(x, y - 1, sIndex + 1, board, word, visited);

    visited[x][y] = false; // backtrack
    return result;
}


    public boolean exist(char[][] board, String word) {
		for (int i=0;i<board.length;i++) {
			for (int j=0;j<board[0].length;j++) {
				if (board[i][j] == word.charAt(0)) {
					boolean[][] visited = new boolean[board.length][board[0].length];
					if (solve(i, j, 0, board, word, visited)) {
						return true;
					}
				}
			}
		}
		return false;
    }
}
