class Solution {
    public void generate(int left,int right,int n,String str,
    List<String> ans) {
        if (str.length()==2*n) {
            if (left==right) {
                ans.add(str);
            }
            return;
        }
        if (left>n || right>n) {
            return;
        }
        generate(left+1,right,n,str+"(",ans);
        if (left>right) {
            generate(left,right+1,n,str+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        generate(0,0,n,"",ans);
        return ans;
    }
}
