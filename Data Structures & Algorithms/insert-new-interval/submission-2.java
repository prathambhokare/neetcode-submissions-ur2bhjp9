class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        int[][] timeline=new int[2*n+2][2];
        int k=0;
        for (int i=0;i<intervals.length;i++) {
            timeline[k][0]=intervals[i][0];
            timeline[k][1]=1;
            timeline[k+1][0]=intervals[i][1]+1;
            timeline[k+1][1]=-1;
            k=k+2;
        }
        timeline[timeline.length-2][0]=newInterval[0];
        timeline[timeline.length-2][1]=1;
        timeline[timeline.length-1][0]=newInterval[1]+1;
        timeline[timeline.length-1][1]=-1;
        Arrays.sort(timeline,(a,b)->{
            if (a[0]!=b[0]) {
                return a[0]-b[0];
            }
            return a[1]-b[1];
        });
        int cnt=0;
        int s=0;
        List<Integer[]> list=new ArrayList<>();
        for (int i=0;i<timeline.length;i++) {
            // System.out.println(timeline[i][0] + " " +timeline[i][1]);
            if (cnt==0) {
                s=i;
            }
            cnt=cnt+timeline[i][1];
            if (cnt==0) {
                list.add(new Integer[]{timeline[s][0],timeline[i][0]});
                cnt=0;
            }
        }
        int[][] mergeinterval=new int[list.size()][2];
        for (int i=0;i<list.size();i++) {
            mergeinterval[i][0]=list.get(i)[0];
            mergeinterval[i][1]=list.get(i)[1]-1;
        }
        return mergeinterval;
    }
}

