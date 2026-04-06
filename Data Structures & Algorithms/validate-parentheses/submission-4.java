class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> st = new Stack<>();
        for (int i=0;i<s.length();i++) {
            char curChar = s.charAt(i);
            if (curChar == '(' || curChar == '{' || curChar == '[') {
                st.push(curChar);
            }
            else {
                if (st.empty()) return false;
                if (!st.empty()) {
                if (curChar == ']' && st.peek()!='[') return false;
                if (curChar == '}' && st.peek()!='{') return false;
                if (curChar == ')' && st.peek()!='(') return false;
                }
                if (!st.empty()) st.pop();
            }
        }
        if (!st.empty()) return false;
        return true;
    }
}
