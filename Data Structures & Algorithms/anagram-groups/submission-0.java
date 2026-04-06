class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> grpAnagram=new HashMap<>();
        for (int i=0;i<strs.length;i++) {
            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String sortedString=new String(ch);
            List<String> anagramlist=grpAnagram.getOrDefault(sortedString,new ArrayList<>());
            anagramlist.add(strs[i]);
            grpAnagram.put(sortedString,anagramlist);
        }
        List<List<String>> ans=new ArrayList<>();
        for (String key : grpAnagram.keySet()) {
            ans.add(grpAnagram.get(key));
        }
        return ans;
    }
}
