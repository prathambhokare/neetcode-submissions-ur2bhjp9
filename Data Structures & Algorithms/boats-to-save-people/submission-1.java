class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int ans=0;
        int i=0;
        int j=people.length-1;
        while (i<=j) {
            int weight=limit-people[j];
            ans=ans+1;
            j=j-1;
            if (i<=j && weight>=people[i]) {
                i=i+1;
            }
        }
        return ans;
    }
}
// 1 2 2 3 3
//1 2 4 5