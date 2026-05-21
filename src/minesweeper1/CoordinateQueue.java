package minesweeper1;

public class CoordinateQueue {

    private static class CoordinateNode {
        int row;   
        int col;  
        CoordinateNode next; 
        
        CoordinateNode(int row, int col) {
            this.row = row;
            this.col = col;
            this.next = null;
        }
    }

    private CoordinateNode head;
    
    private CoordinateNode tail;

    public CoordinateQueue() {
        this.head = null;
        this.tail = null;
    }

    public void enqueue(int row, int col) {
        CoordinateNode newNode = new CoordinateNode(row, col);
        if (tail == null) {
            
            head = newNode;
            tail = newNode;
        } else {
            
            tail.next = newNode;
            tail = newNode;
        }
    }

    public int[] dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Red je prazan, ne može se uzeti element!");
        }
        int row = head.row;
        int col = head.col;
        head = head.next;  
        if (head == null) {
            tail = null;  
        }
        return new int[]{row, col};
    }

    public boolean isEmpty() {
        return head == null;
    }
}

