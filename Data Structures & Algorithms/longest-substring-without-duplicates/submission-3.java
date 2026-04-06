class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int result = 0;
        int maxLenStr = 0;
        Set<Character> charSet = new HashSet<>();
        int i=0;
        int j=0;
        while (i<s.length() && j<s.length()) {
            Character ch = s.charAt(j);
            if (charSet.contains(ch)) {
                charSet.remove(ch);
                while (i<s.length() && ch != s.charAt(i)) {
                    i = i + 1;
                    break;
                }
                i = i + 1;
                if (i>j) return result;
            }
            charSet.add(ch);
            j = j + 1;
            result = Math.max(result, j-i);
        }
        return result;
    }
}
