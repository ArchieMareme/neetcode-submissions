class LinkedList {
    
   // Inner Node class (remove if already defined outside LinkedList)
    private class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node head; //head to keep track of beginning
    private Node tail; //tail to keep track of tail 
    private int size; //size to keep track of number of nodes


    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public int get(int index) {
        
        Node current = head;
        int count = 0;
        int data;
        
        //Only get index if array isn't empty
        if(size != 0) {
        //traverse LL 
        while(current != null) {
          //when index = cuurent
            if(count == index) {
                //return val
                return current.val;
            }
            current = current.next;
            count++;
            }
        }           
        return -1;
    }

    public void insertHead(int val) {
        //create new
        Node newNode = new Node(val);
        
        //if array is empty
        if(size == 0) {
            head = newNode;
            tail = newNode;
        } 
        else {
            //move newNode pointer to head
            newNode.next = head;
            head = newNode;
        }
        size++;     
    }

    public void insertTail(int val) {
        //create Node Object
        Node newNode = new Node(val);

        //instering into empty LL
        if(size == 0) {
            tail = newNode;
            head = newNode;
        } 
        else{ 
            //point tail.next to the new Node
            tail.next = newNode;
            tail = newNode; //set Tail to the newNode
        }
            size++;
    }

    public boolean remove(int index) {
        //check if index is valid
        if(index < 0 || index >= size) {
            return false;
        }

        //if removing at head(0 index)
        if(index == 0){
            head = head.next;
            size--;
            //
            if(size == 0) {
                tail = null;
            }
            return true;
        }
        
        Node current = head;
        int count = 0;

        //traverse to indxex
        while(current != null && current.next != null) {
            if(count == index - 1) {
                //if next node is tail
                if(current.next == tail){
                    tail = current;
                }
                //changing pointers of current Node to the next node 
                current.next = current.next.next;
                size--;
                return true;
            }

                //increment current & count
                current = current.next;
                count++;
        }
                return false;
    }

    public ArrayList<Integer> getValues() {
        Node current = head;
        ArrayList<Integer> values = new ArrayList<>();

        //iterate through LL and add to elemts to array
        while(current != null) {
            //add values to array
            values.add(current.val);
            //increment
            current = current.next;
        }
        //return values array
        return values;
    }
}
