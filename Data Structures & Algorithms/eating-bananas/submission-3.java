class Solution {
    public boolean isPossible(int[] piles,long sum,long h,long mid) {
        long ans=0;
        for (int i=0;i<piles.length;i++) {
            ans=ans+(long)piles[i]/mid;
            if (piles[i]%mid!=0) {
                ans=ans+1;
            }
        }
        if (ans<=h) {
            return true;
        }
        return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long i=0;
        long sum=1;
        for (int k=0;k<piles.length;k++) {
            sum=sum+(long)piles[k];
        }
        long j=sum;
        long ans=0;
        while (i<=j) {
            long mid=(i+j)/2;
            System.out.println(mid);
            if (mid==0) {
                i=i+1;
                continue;
            }
            if (isPossible(piles,sum,h,mid)) {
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
