public class DoublyLL{

    public class Node {
        int data;
        Node next;
        Node prev;
        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    //add
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return ;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        return;
    }
    public void addlast(int data){
        Node newtail = new Node(data);
        size++;
        if(head == null){
            head = tail = newtail;
            return ;
        }
        tail.next = newtail;
        newtail.prev = tail;
        tail = newtail;
        return;


    }
    //printing the list
    public void printLL(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //removing element
    //remove first
    public int removeFirst(){
        if(head == null){
            System.out.println("List is empty");
            return -1;
        }
        if(head == tail){
            int val = head.data;
            head= tail = null;
            size--;
            System.out.println("List is now empty after removing the only element: " + val);
            return val;
        
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }
    //remove last
    public int removeLast(){
        if(head == null){
            System.out.println("List is empty");
            return -1;
        }
        if(head == tail){
            int val = tail.data;
            head = tail = null;
            size--;
            System.out.println("List is now empty after removing the only element: " + val);
            return val;
        }

        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        size--;
        return val;
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public static void main(String args[]){
         DoublyLL dll = new DoublyLL();
         dll.addFirst(3);
            dll.addFirst(2);
            dll.addFirst(1);
            dll.printLL(); //1<->2<->3<->null
            System.out.println("Size of the list: " + dll.size); //Size of the list: 3
            System.out.println(dll.removeFirst()); //removes 1
            dll.printLL(); //2<->3<->null
            System.out.println("Size of the list: " + dll.size); //Size of the list: 2
            dll.addlast(4);
            dll.addlast(5);
            System.out.println(dll.size); //4
            dll.printLL(); //2<->3<->4<->5<->null
            System.out.println(dll.removeLast()); 
            dll.printLL(); //2<->3<->4<->null

    }
}