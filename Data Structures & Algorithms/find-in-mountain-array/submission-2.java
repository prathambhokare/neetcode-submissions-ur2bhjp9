/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length();
        int i=1;
        int j=n-1;
        int peak=0;
        while (i<=j) {
            int mid=(i+j)/2;
            int l=mountainArr.get(mid-1);
            int m=mountainArr.get(mid);
            int r=mountainArr.get(mid+1);
            if (l<m && m<r) {
                i=mid+1;
            }
            else if (l>m && m>r) {
                j=mid-1;
            }
            else {
                peak=mid;
                break;
            }
        }
        // System.out.println("Peak is " + peak);
        i=0;
        j=peak-1;
        while (i<=j) {
            int mid=(i+j)/2;
            int val=mountainArr.get(mid);
            if (val<target) {
                i=mid+1;
            }
            else if (val>target) {
                j=mid-1;
            }
            else {
                return mid;
            }
        }
        i=peak;
        j=n-1;
        while (i<=j) {
            int mid=(i+j)/2;
            int val=mountainArr.get(mid);
            if (val<target) {
                j=mid-1;
            }
            else if (val>target) {
                i=mid+1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }
}