class Pair {
    int idx;
    double val;

    public Pair(int idx,double val) {
        this.idx=idx;
        this.val=val;
    }
}
class Solution {
    public double distance(int idx,int[][] points) {
        int[] point=points[idx];
        int x=point[0];
        int y=point[1];
        return Math.sqrt(x*x+y*y);
    }
    public int[][] kClosest(int[][] points, int k) {
        int[][] ans=new int[k][2];
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->{
            return Double.compare(a.val, b.val); 
        }); 
        for (int i=0;i<points.length;i++) {
            pq.add(new Pair(i,Math.ceil((distance(i,points)))));
        }
        while (k!=0) {
            int idx=pq.peek().idx;
            ans[ans.length-k]=new int[]{points[idx][0],points[idx][1]};
            pq.poll();
            k=k-1;
        }
        return ans;  
    }
}
