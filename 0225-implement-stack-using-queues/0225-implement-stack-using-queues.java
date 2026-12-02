class MyStack {
    Queue<Integer> list = new LinkedList<>();

    public MyStack() {
        
    }
    
    public void push(int x) {

        int size = list.size();
        list.add(x);

        for(int i=0; i<size; i++){
            list.add(list.remove());
        }
    }
    
    public int pop() {
       return list.remove();
    }
    
    public int top() {
        return list.peek();
    }
    
    public boolean empty() {
        return list.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */