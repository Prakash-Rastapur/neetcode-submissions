class BrowserHistory {
    Node head;
    Node curr;
    public BrowserHistory(String homepage) {
        head = new Node(homepage);
        curr = head;
    }
    
    public void visit(String url) {
        Node newNode = new Node(url);
        curr.next = newNode;
        newNode.prev = curr;
        curr = newNode;
    }
    
    public String back(int steps) {
        for (int i = 0; i < steps && curr.prev != null; i++) {
            curr = curr.prev;
        }
        return curr.val;
    }
    
    public String forward(int steps) {
        for (int i = 0; i < steps && curr.next!=null; i++) {
            curr = curr.next;
        }
        return curr.val;
    }
}

class Node {
    Node next;
    Node prev;
    String val;
    Node (String val) {
        this.val = val;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */