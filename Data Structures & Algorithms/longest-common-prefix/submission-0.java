class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans="";
        int minLen=Integer.MAX_VALUE;
        for (int i=0;i<strs.length;i++) {
            minLen=Math.min(minLen,strs[i].length());
        }
        for (int i=0;i<minLen;i++) {
            char val='1';
            for (int j=0;j<strs.length;j++) {
                // System.out.println(strs[j].charAt(i));
                if (val=='1') {
                    val=strs[j].charAt(i);
                    System.out.println(val);
                }
                else {
                    if (val!=strs[j].charAt(i)) {
                        return ans;
                    }
                }
            }
            ans=ans+val;
        }
        return ans;
    }
}