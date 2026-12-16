class MinStack {
    Deque<ArrayList<Integer>> minStack;
    public MinStack() {
        minStack = new ArrayDeque<>();
    }
    public void push(int val) {
        if (!minStack.isEmpty()) {
            ArrayList<Integer> lastPair = minStack.peekFirst();
            if (lastPair.get(1) < val) {
                minStack.push(new  ArrayList<>(Arrays.asList(val, lastPair.get(1))));
            } else {
                minStack.push(new ArrayList<Integer>(Arrays.asList(val, val)));
            }
        } else {
            minStack.push(new ArrayList<Integer>(Arrays.asList(val, val)));
        }
        return ;
    }
    public void pop() {
        minStack.pop();
        return ;
    }
    public int top() {
        return minStack.peekFirst().get(0);
    }
    public int getMin() {
        return minStack.peekFirst().get(1);
    }
}
