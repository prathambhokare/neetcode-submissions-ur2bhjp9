class Solution {
    public int[] getOrder(int[][] tasks) {
        int[][] tasksarr=new int[tasks.length][3];
        for (int i=0;i<tasks.length;i++) {
            tasksarr[i]=new int[]{tasks[i][0],tasks[i][1],i};
        }
        Arrays.sort(tasksarr,(a,b)->{
            if (a[0]!=b[0]) {
                return a[0]-b[0];
            }
            return a[2]-b[2];
        });
        PriorityQueue<Integer[]> pq=new PriorityQueue<>((a,b)->{
            if (a[1]!=b[1]) {
                return a[1]-b[1];
            }
            return a[0]-b[0];
        });
        int time=0;
        int i=0;
        int[] ans=new int[tasks.length];
        int j=0;
        while (i<tasksarr.length || !pq.isEmpty() ) {
            if (pq.isEmpty() && time<tasksarr[i][0]) {
                time=tasksarr[i][0];
            }
            while (i<tasksarr.length && time>=tasksarr[i][0]) {
                pq.add(new Integer[]{tasksarr[i][0],tasksarr[i][1],tasksarr[i][2]});
                i=i+1;
            }
            if (!pq.isEmpty()) {
                ans[j]=pq.peek()[2];
                j=j+1;
                time=time+pq.peek()[1];
                pq.poll();
            }
        }
        return ans;
    }
}