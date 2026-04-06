class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> windowmap=new HashMap<>();
        Map<Character,Integer> tmap=new HashMap<>();
        Set<Character> set=new HashSet<>();
        for (int i=0;i<t.length();i++) {
            char ch=t.charAt(i);
            windowmap.put(ch,0);
            tmap.put(ch,tmap.getOrDefault(ch,0)+1);
            set.add(ch);
        }
        int have=0;
        int need=tmap.size();
        int i=0;
        int j=0;
        String ans="";
        while (i<s.length() && j<s.length()) {
            //increament i
            while (have==need) {
                char ch=s.charAt(i);
                if (tmap.containsKey(ch)) {
                    if (windowmap.get(ch)==tmap.get(ch)) {
                        have=have-1;
                    }
                    windowmap.put(ch,windowmap.get(ch)-1);
                }
                 String val=s.substring(i,j);
                if (ans.equalsIgnoreCase("")) {
                    ans=val;
                }
                else {
                    if (val.length()<ans.length()) {
                        ans=val;
                    } 
                }
                i=i+1;
            }
            char ch=s.charAt(j);
            if (tmap.containsKey(ch)) {
                windowmap.put(ch,windowmap.get(ch)+1);
                if (windowmap.get(ch)==tmap.get(ch)) {
                    have=have+1;
                }
            }
            // System.out.println(have + " " + need);
            j=j+1;
                if (have==need) {
                String val=s.substring(i,j);
                if (ans.equalsIgnoreCase("")) {
                    ans=val;
                }
                else {
                    if (val.length()<ans.length()) {
                        ans=val;
                    } 
                }
            }
        }
            while (have==need && i<s.length()) {
                char ch=s.charAt(i);
                if (tmap.containsKey(ch)) {
                    if (windowmap.get(ch)==tmap.get(ch)) {
                        have=have-1;
                    }
                    windowmap.put(ch,windowmap.get(ch)-1);
                }
                 String val=s.substring(i,j);
                if (ans.equalsIgnoreCase("")) {
                    ans=val;
                }
                else {
                    if (val.length()<ans.length()) {
                        ans=val;
                    } 
                }
                i=i+1;
            }
        return ans;
    }
}

//Window == T
//have == need
//update have Or need
//only when thier count is equal
