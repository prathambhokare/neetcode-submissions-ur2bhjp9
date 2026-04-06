class Solution {

       public char getC(String s, int i) {
        return s.charAt(i);
    }
    public String longestPalindrome(String s) {

        //stores indices of characters appear in string s
        //in a hashmap
        Map<Character, List<Integer>> mp = new HashMap<>();
        for (int i=0;i<s.length();i++) {
            List<Integer> positions = new ArrayList<>();
            if (mp.containsKey(getC(s, i))) {
                positions = mp.get(getC(s, i));
            }
            positions.add(i);
            mp.put(getC(s, i), positions);
        }
        // mp.forEach((key, value) -> {
        //     System.out.println(key + " <-> " + value);
        // });
        String result = "";
        for (int i=0;i<s.length();i++) {
            char ch = getC(s, i);
            List<Integer> positions = mp.get(ch);
            for (int j=positions.size()-1;j>=0;j--) {
                int k = i;
                int l = positions.get(j);
                boolean isPalindrome = true;
                if (positions.get(j)!=i && positions.get(j)>=i) {
                    while (k<=l) {
                        if (getC(s, k) == getC(s, l)) {
                            k  = k + 1;
                            l = l -1;
                            continue;
                        }
                        else {
                            isPalindrome = false;
                            break;
                        }
                    }
                }
                if (isPalindrome) {
                    if (result.length()<(positions.get(j)-i+1)) {
                        // System.out.println(i + " " + j);
                        result = s.substring(i,positions.get(j)+1);
                    }
                    // i = i + j;
                    break;
                }
            }
        }
        return result;
    }

    public int countSubstrings(String s) {
                //stores indices of characters appear in string s
        //in a hashmap
        Map<Character, List<Integer>> mp = new HashMap<>();
        for (int i=0;i<s.length();i++) {
            List<Integer> positions = new ArrayList<>();
            if (mp.containsKey(getC(s, i))) {
                positions = mp.get(getC(s, i));
            }
            positions.add(i);
            mp.put(getC(s, i), positions);
        }
        mp.forEach((key, value) -> {
            System.out.println(key + " <-> " + value);
        });
        int result = 0;
        for (int i=0;i<s.length();i++) {
            char ch = getC(s, i);
            List<Integer> positions = mp.get(ch);
            for (int j=positions.size()-1;j>=0;j--) {
                int k = i;
                int l = positions.get(j);
                boolean isPalindrome = true;
                if (positions.get(j)>=i) {
                    while (k<=l) {
                        if (getC(s, k) == getC(s, l)) {
                            k  = k + 1;
                            l = l -1;
                            continue;
                        }
                        else {
                            isPalindrome = false;
                            break;
                        }
                    }
                }
                else {
                    isPalindrome = false;
                }
                if (isPalindrome) {
                    // if (result.length()<(positions.get(j)-i+1)) {
                    //     // System.out.println(i + " " + j);
                        // result = s.substring(i,positions.get(j)+1);
                    // }
                    // i = i + j;
                    System.out.println(i + " " + positions.get(j));
                    result = result + 1;
                    // break;
                }
            }
        }
        return result;
    }
}
