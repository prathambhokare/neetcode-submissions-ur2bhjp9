class Pair {
    public char ch;
    public int value;

    public Pair(char ch,int value) {
        this.ch=ch;
        this.value=value;
    }
}
class Solution {
    public String reorganizeString(String s) {
        Map<Character,Integer> mp=new HashMap<>();
        for (int i=0;i<s.length();i++) {
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->{
            return b.value-a.value;
        });
        for (Character key : mp.keySet()) {
            pq.add(new Pair((char)key,(int)mp.get(key)));
        }
        String ans="";
        if (pq.peek().value>(int) Math.ceil(s.length()/2.0)) {
            System.out.println("True Here" + (int) Math.ceil(s.length()/2.0));
            return ans;
        }
        char lastselected='0';
        while (!pq.isEmpty()) {
            char chval=pq.peek().ch;
            if (lastselected==pq.peek().ch) {
                Pair val=pq.poll();
                chval=pq.peek().ch;
                Pair valpeek=pq.poll();
                val.value=val.value;
                if (val.value!=0) {
                    pq.add(val);
                }
                valpeek.value=valpeek.value-1;
                if (valpeek.value!=0) {
                    pq.add(valpeek);
                }
            }
            else {
                Pair val=pq.poll();
                val.value=val.value-1;
                if (val.value!=0) {
                    pq.add(val);
                }
            }
            ans=ans+chval;
            lastselected=chval;
        }
        return ans;
    }
}

// cccad
// cacda