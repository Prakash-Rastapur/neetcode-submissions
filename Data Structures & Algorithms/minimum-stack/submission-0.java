class MinStack {

    ArrayList<Integer> stack;
    int smallestTillDate = 0;
    ArrayList<Integer> minStack = new ArrayList<>();
    public MinStack() {
        stack = new ArrayList<>();
    }
    
    public void push(int val) {
        if(minStack.size() == 0) minStack.add(val);
        else if (minStack.get(minStack.size()-1)>val) minStack.add(val);
        else minStack.add(minStack.get(minStack.size()-1));
        stack.add(val);
    }
    
    public void pop() {
        stack.remove(stack.size()-1);
        minStack.remove(minStack.size()-1);
    }
    
    public int top() {
        return stack.get(stack.size()-1);
    }
    
    public int getMin() {
        return minStack.get(minStack.size()-1);
    }
}
