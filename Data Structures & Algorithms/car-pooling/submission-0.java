class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[][] timeline=new int[trips.length*2][2];
        int k=0;
        for (int i=0;i<trips.length;i++) {
            timeline[k][0]=trips[i][1];
            timeline[k][1]=trips[i][0];
            timeline[k+1][0]=trips[i][2];
            timeline[k+1][1]=-trips[i][0];
            k=k+2;
        }
        Arrays.sort(timeline,(a,b)->{
            return a[0]-b[0];
        });
        // for (int i=0;i<timeline.length;i++) {
        //     System.out.print(timeline[i][0] + " " + timeline[i][1] + " ");
        // }
        // System.out.println();
        int totalpassenger=0;
        for (int i=0;i<timeline.length;i++) {
            totalpassenger=totalpassenger+timeline[i][1];
            if (totalpassenger>capacity) {
                return false;
            }
        }
        return true;
    }
}

// 1 2 | 2 4 
// 4 4   