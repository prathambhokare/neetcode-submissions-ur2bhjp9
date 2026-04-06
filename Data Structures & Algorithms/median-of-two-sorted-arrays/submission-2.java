class Solution {
    public void push(PriorityQueue<Integer> pq,
    PriorityQueue<Integer> pq1,int num) {
        // System.out.println("The value of number is " + num);
        // if (pq.size()==pq1.size()) {
        //     if (!pq1.isEmpty() && num>pq1.peek()) {
        //         pq.add(pq1.peek());
        //         pq1.poll();
        //         pq1.add(num);
        //     }
        //     // else {
        //     //     pq.add(num);
        //     // }
        // }
        // else {
        //     pq1.add(num);
        // }
            while (!pq1.isEmpty() && pq.size()<=pq1.size()) {
                pq.add(pq1.peek());
                pq1.poll();
            }
            pq1.add(num);
        // }
    }
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
       PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->{
        return b-a;
       });
       PriorityQueue<Integer> pq1=new PriorityQueue<>();
       int i=0;
       int j=0;
       while (i<nums1.length && j<nums2.length) {
        if (nums1[i]>nums2[j]) {
            push(pq,pq1,nums2[j]);
            j=j+1;
        }
        else {
            push(pq,pq1,nums1[i]);
            i=i+1;
        }
       }
       while (i<nums1.length) {
        push(pq,pq1,nums1[i]);
        i=i+1;
       }
       while (j<nums2.length) {
        push(pq,pq1,nums2[j]);
        j=j+1;
       }
    //    while (!pq1.isEmpty() && pq.size()<=pq1.size()) {
    //      pq.add(pq1.peek());
    //      pq1.poll();
    //    }
       if ((nums1.length+nums2.length)%2!=0) {
        if (!pq.isEmpty()) {
            return (double)pq.peek();
        }
        return (double)pq1.peek();
       }
       return (double)(pq.peek()+pq1.peek())/2;
    }
}
