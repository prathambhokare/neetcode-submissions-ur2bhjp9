class Solution {
    public String generateKey(int i,int j) {
        return i+"|"+j;
    }
    public int minDistance(int i,int j,String word1,String word2,
    Map<String,Integer> memo) {

        if (i>=word1.length()) {
            return word2.length()-j;
        }

        if (j>=word2.length()) {
            return word1.length()-i;
        }
        if (memo.containsKey(generateKey(i,j))) {
            return memo.get(generateKey(i,j));
        }
        int ans=10000;
        if (word1.charAt(i)==word2.charAt(j)) {
            int match=minDistance(i+1,j+1,word1,word2,memo);
            ans=Math.min(ans,match);
        }
        else {
            int insert=1+minDistance(i,j+1,word1,word2,memo);
            int delete=1+minDistance(i+1,j,word1,word2,memo);
            int replace=1+minDistance(i+1,j+1,word1,word2,memo);
            ans=Math.min(ans,Math.min(insert,Math.min(delete,replace)));
        }
        memo.put(generateKey(i,j),ans);
        return ans;
    }
    public int minDistance(String word1, String word2) {
        Map<String,Integer> memo=new HashMap<>();
        return minDistance(0,0,word1,word2,memo);
    }
}
