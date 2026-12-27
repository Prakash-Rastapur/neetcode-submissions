class MyLinkedList {

    private int size;
    private Node head;

    public MyLinkedList() {
        head = new Node(0);
        size = 0;
    }
    
    public int get(int index) {
        if(index >= size) return -1;
        Node curr = head.next;
        for (int i =0;i<index;i++) {
            curr = curr.next;
        }
        return curr.val;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head.next;
        head.next = newNode;
        size++;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        Node curr = head;
        while(curr.next!=null) {
            curr = curr.next;
        }
        curr.next = newNode;
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index>size) return;
        Node newNode = new Node(val);
        Node curr = head;
        int i = 0;
        while(i < index) {
            curr = curr.next;
            i++;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index>=size) return;
        Node curr = head;
        for (int i = 0; i <index;i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;
        size--;
    }
}

class Node {
    int val;
    Node next;
    public Node (int val) {
        this.val = val;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */