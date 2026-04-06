class Solution {

    public boolean isInDiagonalRange(int x, int y, int n, int i, int j) {

        while (x<n && y<n) {
            if (i == x && j == y) return false;
            x = x + 1;
            y = y + 1;
        }
        while (x>=0 && y>=0) {
            if (i == x && j == y) return false;
            x = x - 1;
            y = y - 1;
        }
        while (x>=0 && y<n) {
            if (i == x && j == y) return false;
            x = x - 1;
            y = y + 1;
        }
        while (x<n && y>=0) {
            if (i == x && j == y) return false;
            x = x +1;
            y = y - 1;
        }
        return true;
    }

    public String updateCharAt(String s, int index, char newChar) {
        if (index < 0 || index >= s.length()) {
            throw new IllegalArgumentException("Index out of bounds");
        }

        return s.substring(0, index) + newChar + s.substring(index + 1);
    }


    public boolean isSafeToPlace(int x, int y, List<String> board) {
        for (int i = 0; i < x; i++) {
            int qCol = board.get(i).indexOf('Q');
            if (qCol == y || Math.abs(x - i) == Math.abs(y - qCol)) {
                return false;
            }
        }
        return true;
    }


    public void solve(int sIndex, int n, List<List<String>> result, List<String> ans) {

        if (sIndex == n) {
            result.add(new ArrayList<>(ans));
            return;
        }

        for (int i=0;i<n;i++) {
            if (isSafeToPlace(sIndex, i, ans)) {
                String ansVal = updateCharAt( ans.get(sIndex), i, 'Q');
                // System.out.println(ansVal);
                ans.set(sIndex, ansVal);
                solve(sIndex + 1, n, result, ans);
                ansVal = updateCharAt( ans.get(sIndex), i, '.');
                ans.set(sIndex, ansVal);
            }
        }    
    }

    public List<List<String>> solveNQueens(int n) {
        
        List<List<String>> result = new ArrayList<>();
        List<String> ans = new ArrayList<>();
        for (int i=0;i<n;i++) {
            String ansVal = ".".repeat(n);
            ans.add(ansVal);
        }
        solve(0, n, result, ans);
        return result;
    }
}
