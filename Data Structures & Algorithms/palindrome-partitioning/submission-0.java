class Solution {

    public boolean isPalindrome(String s) {

        System.out.println(s);

        int i=0;
        int j=s.length()-1;
        while (i<j) {
            if (s.charAt(i)!=s.charAt(j)) {
                return false;
            }
                           i = i + 1;
                j = j - 1;
        }
        return true;
    }

    public void solve(String s, List<List<String>> result, List<String> ans) {

        if (s == "") {
            result.add(new ArrayList<>(ans));
            return;
        }
        for (int i=0;i<s.length();i++) {
            if (isPalindrome(s.substring(0,i+1))) {
                ans.add(s.substring(0,i+1));
                String remString = s.substring(i+1);
                solve(remString, result, ans);
                ans.remove(ans.size()-1);
            }
            // return;
        }
        return;
    }

    public List<List<String>> partition(String s) {
        
        List<List<String>> result = new ArrayList<>();
        solve(s, result, new ArrayList<>());
        return result;
    }
}
