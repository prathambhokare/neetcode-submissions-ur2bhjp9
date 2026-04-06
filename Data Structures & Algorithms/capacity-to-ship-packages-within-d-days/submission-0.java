class Solution {
    public boolean isPossible(int[] weights,long mid,int days) {
        int ships=1;
        int weight=0;
        for (int i=0;i<weights.length;i++) {
            if (weights[i]>mid) {
                return false;
            }
            weight=weight+weights[i];
            if (weight>mid) {
                ships=ships+1;
                weight=weights[i];
            }
        }
        if (weight>mid) {
            ships=ships+1;
        }
        if (ships<=days) {
            return true;
        }
        return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        long i=1;
        long sum=0;
        for (int k=0;k<weights.length;k++) {
            sum=sum+(long)weights[k];
        }
        long ans=0;
        long j=sum;
        while (i<=j) {
            long mid=(long)(i+j)/2;
            if (isPossible(weights,mid,days)) {
                ans=mid;
                j=mid-1;
            }
            else {
                i=mid+1;
            }
        }
        return (int)ans;
    }
}