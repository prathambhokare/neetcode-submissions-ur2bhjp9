class Solution {

    public String encode(List<String> strs) {
        String encodedString = "";
        for (int i=0;i<strs.size()-1;i++) {
            encodedString = encodedString + strs.get(i) + ";";
        }
        if (strs.size()>0) {
            encodedString = encodedString + strs.get(strs.size()-1);
        }
        return encodedString;
    }

    public List<String> decode(String str) {
        String[] strArray = str.split(";");
        if (strArray.length == 1 && strArray[0] == "") {
            return new ArrayList<String>();
        }
        return Arrays.asList(strArray);
    }
}
