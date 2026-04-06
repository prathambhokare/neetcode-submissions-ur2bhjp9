class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq=new int[26];
        for (int i=0;i<tasks.length;i++) {
            freq[tasks[i]-'A']=freq[tasks[i]-'A']+1;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->{
            return b-a;
        });
        for (int i=0;i<freq.length;i++) {
            if (freq[i]>0) {
                pq.add(freq[i]);
            }
        }
        int ans=0;
        while (!pq.isEmpty()) {
            List<Integer> ansval=new ArrayList<>();
            int taskExecuted=0;
            for (int i=0;i<n+1;i++) {
                if (!pq.isEmpty()) {
                    int top=(int)pq.peek();
                    pq.poll();
                    top=top-1;
                    taskExecuted=taskExecuted+1;
                    if (top>0) {
                        ansval.add(top);
                    }
                }
            }
            for (int i=0;i<ansval.size();i++) {
                // if (ansval.get(i)>0) {
                    pq.add(ansval.get(i));
                // }
            }
            if (pq.isEmpty()) {
                ans=ans+taskExecuted;
            }
            else {
                ans=ans+n+1;
            }
        }
        return ans;
    }
}

// A B C

// A B C idle
// A idl idl idl
// A

// X Y 

// A B   
// A B

