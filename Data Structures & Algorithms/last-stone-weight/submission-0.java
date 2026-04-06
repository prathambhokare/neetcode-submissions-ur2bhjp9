class Solution {
    public int lastStoneWeight(int[] stones) {
        int ans=0;
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->{
            return b-a;
        });
        for (int i=0;i<stones.length;i++) {
            pq.add(stones[i]);
        }
        while (!pq.isEmpty()) {
            if (pq.size()==1) {
                ans=pq.peek();
                return ans;
            }
            int x=pq.peek();
            pq.poll();
            int y=pq.peek();
            pq.poll();
            System.out.println(x + " " + y);
            if (x<y) {
                pq.add(y-x);
            }
            else {
                pq.add(x-y);
            }
        }
        return 0;
    }
}
