class Solution {
    // int ans=0;
    public String generateKey(String str, int idx) {
        return idx+"|"+str;
    }
    public int subsequences(int idx,String s,String t,String str,
    Map<String,Integer> memo) {
        
        if (idx>s.length()) return 0;

        if (idx==s.length()) {
            if (str.equals(t)) {
                return 1;
            }
            return 0;
        }

        // if (memo.containsKey(generateKey(str,idx))) {
        //     return memo.get(generateKey(str,idx));
        // }

        int ans=subsequences(idx+1,s,t,str+s.charAt(idx),memo);
        ans=ans+subsequences(idx+1,s,t,str,memo);
        memo.put(generateKey(str,idx),ans);
        return ans;
    }
    public int numDistinct(String s, String t) {
        Map<String,Integer> memo=new HashMap<>();
        return subsequences(0,s,t,"",memo);
    }
}

//    c a t
// c  1 0 0
// a  1 2
// a  1
// a  1
// t  1
  
//    x y
// x  1 0
// x  2 0
// y  2 3
// x  3 1
// y  0 4