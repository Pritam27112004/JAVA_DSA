// import java.util.LinkedList;
// public class linked{
//     public static void main(String args[]){
//         LinkedList<Integer> list = new LinkedList<>();
//         list.add(1);
//         list.add(2);
//         System.out.println(list);
//         System.out.println(list.getFirst());
//     }
// }

//swapping nodes in a linkedlist
public class linked {
    public static class Node{
        int data; // for storing the data
        Node next; //to point to the next node

        public Node(int data){
            this.data = data;
            this.next = null;

        }
    }

    public static Node head;
    public static Node tail; 
    public void addFirst(int data){
        //step1 = create new node
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return ;
        }

        //step2 == new Node next = head
        newNode.next = head; //linking two nodes

        //step 3 == head = newnode
        head = newNode; //head is pointing towards new node


    }
    
    public void printList(){
        if(head == null){
            System.out.print("linkedlist is empty");
            return;
        }
        Node temp = head; //initially temp is pointing towards head
        while(temp!=null){ //null is the end of linkedlist
            System.out.print(temp.data + "->");
            temp = temp.next;

        }
        System.out.println("null"); 
    }
    //swap two nodes
    public void swap(int x,int y){
       Node temp = head;
       while(temp.data != x){
        temp = temp.next;
       }
       Node a = temp;
       temp = head;
         while(temp.data != y){
          temp = temp.next;
         }
        Node b = temp;
        Node temp2 = head;
        while(temp2 != null){
            if(temp2.next == a){
                b.next = a.next;
                temp.next = b;
            }
            temp2 = temp2.next;
            if(temp2.next == b){
                a.next = b.next;
                temp2.next = a;
            }
        }
    }

  public static void main(String args[]){
    linked ll = new linked();
    ll.addFirst(2);
    ll.addFirst(1);
    ll.addFirst(0);
    ll.addFirst(4);
    ll.addFirst(3);
    ll.printList(); 
    ll.swap(3,4);
    ll.printList();
  }
}
