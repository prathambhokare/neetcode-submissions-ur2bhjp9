class Solution {
    public boolean isMatch(String s, String p) {
        return ismatch(0, 0, s, p);
    }
    
    private boolean ismatch(int i, int j, String s, String p) {
        // Base case: both strings exhausted
        if (j >= p.length()) {
            return i >= s.length();
        }
        
        // Check if current characters match
        boolean firstMatch = (i < s.length()) && 
                             (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.');
        
        // Handle '*' - it applies to the character BEFORE it
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            // Two choices:
            // 1. Skip the pattern (0 occurrences of preceding char)
            // 2. Use the pattern if first char matches (1+ occurrences)
            return ismatch(i, j + 2, s, p) || 
                   (firstMatch && ismatch(i + 1, j, s, p));
        }
        
        // No '*', just match current character
        return firstMatch && ismatch(i + 1, j + 1, s, p);
    }
}