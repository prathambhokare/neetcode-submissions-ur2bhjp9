class Solution {
    public int trap(int[] height) {
       int[] maxleft=new int[height.length]; 
       int[] maxright=new int[height.length];
       Arrays.fill(maxleft,Integer.MAX_VALUE);
       Arrays.fill(maxright,Integer.MAX_VALUE);
       maxleft[0]=0;
       for (int i=1;i<height.length;i++) {
        maxleft[i]=Math.max(maxleft[i-1],height[i-1]);
       }
       maxright[maxright.length-1]=0;
       for (int i=height.length-2;i>=0;i--) {
        maxright[i]=Math.max(maxright[i+1],height[i+1]);
       }
       int ans=0;
       for (int i=0;i<height.length;i++) {
        int value=Math.min(maxleft[i],maxright[i])-height[i];
        if (value>=0) {
            ans=ans+value;
        }
       }
       return ans;
    }
}
