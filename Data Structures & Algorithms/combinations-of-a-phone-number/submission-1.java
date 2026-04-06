class Solution {

    public String getCharOnDigit(char digit) {

        int numDigit = digit - '0';
        String[] phoneKeyBoard = new String[] {
            "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };

        return phoneKeyBoard[numDigit];
    }

    public void solve(int sIndex, String digits, List<String> result, String ans) {

        if (sIndex == digits.length()) {
            result.add(ans);
            return;
        }

        char ansVal = digits.charAt(sIndex);
        String keypad = getCharOnDigit(ansVal);
        for (int i=0;i<keypad.length();i++) {
            ans = ans + keypad.charAt(i);
            solve(sIndex + 1, digits, result, ans);
            ans = ans.substring(0, ans.length()-1);
        }
        return;
    }

    public List<String> letterCombinations(String digits) {
        
        List<String> result = new ArrayList<>();
        if (digits == "") return result;
        solve(0, digits, result, "");
        return result;
    }
}
