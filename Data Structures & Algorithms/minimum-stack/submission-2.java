class MinStack {

    List<Integer> stack;
    PriorityQueue<Integer> pq;

    public MinStack() {
        this.stack = new ArrayList<>();
        this.pq = new PriorityQueue<>();
    }
    
    public void push(int val) {
        pq.add(val);
        stack.add(val);
    }
    
    public void pop() {
        pq.remove(this.top());
        stack.remove(stack.size()-1);
    }
    
    public int top() {
        return stack.get(stack.size() - 1);
    }
    
    public int getMin() {
        return pq.peek();
    }
}
