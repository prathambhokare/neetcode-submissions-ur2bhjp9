class Solution {
    public String calculateKey(String str) {
        // System.out.println(str);
        int[] count = new int[26];
        for (int i=0;i<str.length();i++) {
            char ch = str.charAt(i);
            count[ch - 'a'] ++;
        }
        return Arrays.toString(count);
    }

    public boolean checkInclusion(String s1, String s2) {
        
        int i = 0;
        int j = 0;
        String ans = "";
        if (s1.length() > s2.length()) return false;
        String actualKey = calculateKey(s1);
        for (int m=0;m<s1.length();m++) {
            ans = ans + s2.charAt(m);
        }
        String key = calculateKey(ans);
        // System.out.println(key + " => ");
        if (actualKey.equals(key)) return true;
        j = s1.length();
        // System.out.println(ans);
        while (j<s2.length()) {
            ans = ans.substring(1) + s2.charAt(j);
            // System.out.println(ans);
            key = calculateKey(ans);
            // System.out.println(key + " => ");
            if (actualKey.equals(key)) return true;
            j = j + 1;
            i = i + 1;
        }
        return false;
    }
}
