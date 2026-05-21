package minesweeper1;

public class MyLinkedList {

    private NodeMove head;

    private NodeMove tail;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insert(Move move) {
        NodeMove newNode = new NodeMove(move);

        if (head == null) {
          
            head = newNode;
            tail = newNode;
        } else {
           
            tail.next = newNode;
            tail = newNode;
        }
    }

    public NodeMove getHead() {
        return head;
    }

    public int size() {
        int count = 0;
        NodeMove current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
}

