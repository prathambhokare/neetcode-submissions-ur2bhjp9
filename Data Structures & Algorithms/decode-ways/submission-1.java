class Solution {
    
    public char getC(String s, int i) {

        return s.charAt(i);
    }

    public boolean check(String s, int level, boolean valueCheck) {
        boolean ans = false;
        if (valueCheck) {
            int digit = Integer.parseInt(s.substring(level, level + 2));
//            System.out.println("digit " + digit);
            if (digit >= 10 && digit <= 26) ans = true;
        } else {
            int digit = Integer.parseInt(s.substring(level, level + 1));
//            System.out.println(digit);
            if (digit >= 1 && digit <= 9) ans = true;
        }
        return ans;
    }

    //number of possible ways to decode given string till
    //given level
    public int rec(int level, String s, int[] dp) {

        if (level == s.length()) return 1;

        if (getC(s, level)=='0') return 0;

        if (dp[level]!=-1) return dp[level];

        int ans = 0;
        if ((level+1) < s.length() && getC(s, level+1)=='0') {
            if (check(s, level, true)) {
                ans = ans + rec(level+2, s, dp);
            }
        }
        else {
            if  (check(s, level, false)) ans =   ans + rec(level+1, s, dp);
            if ((level+1) < s.length() && check(s, level, true)) ans = ans + rec(level+2, s, dp);
        }
        return dp[level] = ans;
    }
    public int numDecodings(String s) {
        int[] dp = new int[101];
        Arrays.fill(dp, -1);
        return rec(0, s, dp);
    }
}
