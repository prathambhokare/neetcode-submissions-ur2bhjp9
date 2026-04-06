class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int sum=0;
        int i=0;
        int j=0;
        int ansmax=Integer.MAX_VALUE;
        while (j<k) {
            sum=sum+Math.abs(arr[j]-x);
            j=j+1;
        }
        ansmax=Math.min(ansmax,sum);
        int ansi=0;
        int ansj=k-1;
        j=k;
        List<Integer> ans=new ArrayList<>();
        while (j<arr.length) {
            // System.out.println("The value of sum is " + sum);
            sum=sum-Math.abs(arr[i]-x);
            sum=sum+Math.abs(arr[j]-x);
            i=i+1;
            j=j+1;
            // System.out.println("The value of sum is " + sum + " " +ansmax);
            if (sum<ansmax) {
                ansi=i;
                ansj=j-1;
                ansmax=sum;
            }
        }
        for (int m=ansi;m<=ansj;m++) {
            ans.add(arr[m]);
        }
        return ans;
    }
}