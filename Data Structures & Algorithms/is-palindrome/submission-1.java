class Solution {
    public boolean isAlphaNumeric(char ch) {

        if (ch >= 'a' && ch <= 'z') return true;
        if (ch >= 'A' && ch <= 'Z') return true;
        if (ch >= '0' && ch <= '9') return true;
        return false;
    }
    public boolean isPalindrome(String s) {


        int i = 0;
        int j = s.length() - 1;
        while (i<=j) {

            System.out.println(s.charAt(i) + " " + s.charAt(j));

            boolean status = false;

            while (i < s.length() && !isAlphaNumeric(s.charAt(i))) {
                i = i + 1;
                status = true;
                if (i>=s.length()) return true;
            }

            // if (status) i = i + 1;

            // status = tu;

            while (j>=0 && !isAlphaNumeric(s.charAt(j))) {
                j = j - 1;
                status = true;
                if (j<0) return true;
            }

            // if (status) j = j - 1; 
        

            if (Character.toUpperCase(s.charAt(i))!=Character.toUpperCase(s.charAt(j))) return false;
            i = i + 1;
            j = j - 1;
        }

        return true;
    }
}
