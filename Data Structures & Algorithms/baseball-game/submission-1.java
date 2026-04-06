class Solution {
    public int calPoints(String[] operations) {
        int ans=0;
        Stack<Integer> st=new Stack<Integer>();
        for (int i=0;i<operations.length;i++) {
            if (operations[i].equalsIgnoreCase("+")) {
                int x=st.peek();
                st.pop();
                int y=st.peek();
                st.pop();
                System.out.println(x + " " + y);
                st.push(y);
                st.push(x);
                st.push(x+y);
            }
            else if (operations[i].equalsIgnoreCase("D")) {
                st.push(st.peek()*2);
            }
            else if (operations[i].equalsIgnoreCase("C")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            }
            else {
                st.push(Integer.parseInt(operations[i]));
            }
        }
        while (!st.isEmpty()) {
            ans=ans+st.peek();
            // System.out.println(st.peek() + " ");
            st.pop();
        }
        return ans;
    }
}