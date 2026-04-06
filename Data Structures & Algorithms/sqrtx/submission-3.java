class Solution {
    public boolean isPossible(long mid, long x) {
        if (mid*mid<=x) {
            return true;
        }
        return false;
    }
    public int mySqrt(int x) {
        long i=1;
        long j=x;
        long ans=0;
        while (i<=j) {
            long mid=i+(j-i)/2;
            if (isPossible(mid,x)) {
                ans=mid;
                i=mid+1;
            }
            else {
                j=mid-1;
            }
        }
        return (int)ans;
    }
}