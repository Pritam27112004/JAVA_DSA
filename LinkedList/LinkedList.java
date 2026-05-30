//creating first node
// public class LinkedList {
//     public static class Node{
//         int data; // for storing the data
//         Node next; //to point to the next node

//         public Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }
     //defining tail and head

//     public static Node head;
//     public static Node tail;
//     public static void main(String[] args) {
//         LinkedList ll = new LinkedList();
//         ll.head = new Node(1);  //creating head node having data stored as 1
//         ll.head.next = new Node(2);  //creating next linked list having data of 2

//     }
// }

//adding nodes
public class LinkedList {
    public static class Node{
        int data; // for storing the data
        Node next; //to point to the next node

        public Node(int data){
            this.data = data;
            this.next = null;

        }
    }
    //defining tail and head

    public static Node head;
    public static Node tail;
    public static int size; //to track the size of linkedlist

    //creating function for adding head
    public void addFirst(int data){//no need to declare it as a static function as 
    //main function call static function only however we will be using linkedlist object so we can call anyfunction inside it

        //step1 = create new node
        Node newNode = new Node(data);
        size++; 
        if(head == null){
            head = tail = newNode;
            return ;
        }

        //step2 == new Node next = head
        newNode.next = head; //linking two nodes

        //step 3 == head = newnode
        head = newNode; //head is pointing towards new node


    }
    public void addLast(int data){
        //step 1 -- create new node
        Node newNodeLast = new Node(data);
        size++;
        if(head == null){
            head = tail = newNodeLast;
            return ;
        }
        //step 2 -- pointing the existing tail to new node
        tail.next = newNodeLast;
        //step 3-- making last node as tail
        tail = newNodeLast;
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
    public void addMiddle(int data,int idx){
        //if we are inserting at first or head then call add first
        if(idx == 0){
            addFirst(data);
            return;
        }
        //creating the new node
        Node newNode = new Node(data);
        size++;
        //take a temporary to track the position
        Node temp = head; //initially temp is pointing towards the head
        int i = 0;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        //now inserting the node
        //step 1 -- where the temp is pointing the new node is pointing there
        newNode.next = temp.next;
        //step 2 -- temp is pointing to new node
        temp.next = newNode;

    }
    //removing node
    //removing from first
    public int removeFirst(){ //i will return the removed data of node thats why wrote int
        //if the linkedlist is empty
        if(head == null){
            System.out.println("LinkedList is empty");
            return -1; //returning -1 if linkedlist is empty
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        //the value i am deleting is the data of head
        int val = head.data;
        head = head.next; //head is pointing to next node or next node is the new head
        size--;
        return val;
    }
     //remove from last
     public int removeLast(){
        //if the linkedlist ios empty
        if(size == 0){
            System.out.println("LinkedList is empty");
            return -1; 
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        //other wise we have to traverse on the linkedlist and then go upto size-2
        Node previous = head;
        for(int i =0;i<size-2;i++){
            previous = previous.next;

        }
        int val = previous.next.data;
        previous.next = null;
        tail = previous; //tail is now pointing to current previous node
        size--;
        return val;
     }
     //search in a linkedlist
     public int search(int key){
        Node temp = head;
        int i = 0;
        while(temp != null){
            if(temp.data == key){
                return i;
            }else{
                temp = temp.next;
                i++;
            }

        }
        return -1; 
     }
     //searching using recursion

     public int searchRecur(Node head,int key){
        if(head == null){
            return -1; 
        }else if(head.data == key){
            return 0;
        }
        int idx = searchRecur(head.next, key);
        if(idx == -1){
            return -1; //if not found
        }else{
            return idx+1; 
        }
     }
     //reversing a linkedlist
     public void reverse(){
        //the node before head is null
        Node prev = null;
        Node next;
        Node curr  = tail =  head; //after reversing the head will become tail so the head value is stored in curr and tail
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev; //head is now pointing to the previous node which is the new head which was tail before reversing
     }
     //delete nth node from end
     public void deleteNthFromEnd(int n){
        //calculate size of the linkedlist
        int sz = 0;
        Node temp = head;
        while(temp != null){
            
            temp = temp.next;
            sz++;
        }
        //now start deleting the node 
        //deleting head -- corner case
        if( n == sz){//the nth element from end of the linkedlist is the head where n is equivalent to head
            head = head.next; //remove first node , 
            return;

        }
        //sz-n
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while(i < iToFind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
     }
     //checking if the likedlist is palindrome or not
     //finding mid node -- slow fast approach
     public Node findMid(Node head){
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next; //slow will move one step
            fast = fast.next.next; //fast will move two steps
        }
        return slow; //slow will be at mid node
     }

     //now checking pallindrome
     public boolean isPalindrome(){
        //corner case -- if linkedlist is empty or has only one element
        if(head == null || head.next == null){
            return true; 
        }
        //step 1 -- find mid node
        Node mid = findMid(head);
        //step 2 -- reverae 2nd half
        Node prev = null;
        Node curr = mid;
        Node next;
        while(curr != null){
            next = curr.next; //store next node
            curr.next = prev; //point current node to previous node
            prev = curr; //move previous to current
            curr = next; //move current to next
        }
        Node right = prev;
        Node left = head;
     //step 3 -- check left and right half
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
            

     }
     return true;
}
//checking loop in a linkedlist --> floyds cycle finding algorythm
public boolean hasloop(){
    Node slow = head;
    Node fast = head;
    while(fast != null && fast.next != null){
        slow = slow.next; //slow will move one step
        fast = fast.next.next; //fast will move two steps
        if(slow == fast){ //if both are equal then there is a loop
            return true;
        }
    }
    return false; 
}
//removing loop or cycle in likedlist
public void removeCycle(){
    //detect loop
    Node slow = head;
    Node fast = head;
    boolean cycle = false; // for tracking whether cycle exist or not
    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
        if(slow == fast){
            cycle = true;
            break;
            
        }
    }
    if(cycle = false){
        return;
    }
    //find meeting point / point of cycle creatinon
    slow = head;
    Node prev = null;
    while(slow != fast){
        prev = fast; //prev will be the node before slow
        //when this loop will stop then fast = last and previous will be previous node of fast
        slow = slow.next;
        fast = fast.next;
    }
    //remove cycle --> prev.next = null;
    prev.next = null; 
}

//merge sort
public Node getMid2(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; //mid node
    }
    public Node merge(Node left, Node right){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;
        while(left != null && right != null){
            if(left.data<= right.data){
                temp.next = left; //linking the left node
                left = left.next; //moving to next node
                temp = temp.next; //moving temp to next node
            }else{
                temp.next = right;
                right = right.next;
                temp = temp.next;
            }
        }
        //for rest of the element run loop again
        while(left != null){
            temp.next = left;
            left = left.next;
            temp = temp.next;
        }
        while(right != null){
            temp.next = right;
            right = right.next;
            temp = temp.next;
        }
        return mergedLL.next; //returning the next node as first node is dummy
    }
    //merge sort
    public Node mergeSort(Node head){
        //base case if the linked list is null or have one node then its already sorted
        if(head == null || head.next == null){
            return head;
        }
        //FIND MID
          Node mid = getMid2(head); 
          Node rightHead = mid.next;
          mid.next = null; //breaking the link
          Node leftHead = head;
        //LEFT SIDE SORT
        Node newLeft = mergeSort(leftHead);
        //RIGHT SIDE SORT
        Node newRight = mergeSort(rightHead);

        //MERGE
        return merge(newLeft, newRight);
        
    }
    //zigzag linkedlist
    public void zigzag(){
        //find mid
        Node slow = head;
        Node fast = head.next;
        while(fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;
        //reverse 2nd half
        Node cur = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        while(cur != null){
            next = cur.next; 
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        Node leftH = head;
        Node rightH = prev; 
        Node nextL, nextR;

        //alternate merge - zigzag merge
        while(leftH != null && rightH != null){
            //merging in zigzag fasion
            nextL = leftH.next; 
            leftH.next = rightH; 
            nextR = rightH.next;
            rightH.next = nextL;
            //updatiing
            leftH = nextL; 
            rightH = nextR; 
    }
    }
public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        // ll.head = new Node(1);  //creating head node having data stored as 1
        // ll.head.next = new Node(2);  //creating next linked list having data of 2
        // ll.printList(); //linkedlist is empty
        // ll.addFirst(4); 
        // ll.addFirst(6);
        // ll.printList(); // 6->4->null
        // ll.addLast(7);
        // ll.addLast(8);
        // ll.printList(); //6->4->7->8->null
        // ll.addMiddle(9,2);
        // ll.printList();  //6->4->9->7->8->null
        // //printing the size of linkedlist
        // System.out.println(ll.size);//5
        // System.out.println(ll.removeFirst()); //6
        // ll.printList(); //4->9->7->8->null
        // System.out.println(ll.size); //4
        // System.out.println(ll.removeLast());//8
        // ll.printList(); //4->9->7->null
        // System.out.println(ll.size); //3
        // System.out.println(ll.search(9)); //1
        // System.out.println(ll.search(10)); //-1
        // System.out.println(ll.searchRecur(ll.head, 7));  //2
        // ll.reverse();
        // ll.printList(); //7->9->4->null
        // ll.deleteNthFromEnd(2); 
        // ll.printList(); //7->4->null 

        //checling loop in a linkledlist
        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = head;
        // //1->2->3->1
        // System.out.println(ll.hasloop()); //true
        // head = new Node(1);
        // head.next = new Node(2);
        // head.next.next = new Node(3);
        // head.next.next.next = null;
        // //1->2->3->null
        // System.out.println(ll.hasloop()); //false


        // head = new Node(1);
        // Node temp = new Node(2);
        // head.next = temp;
        // head.next.next = new Node(3);
        // head.next.next.next = temp;
        
        // //1->2->3->2
        // System.out.println(ll.hasloop()); //true
        // ll.removeCycle();
        // System.out.println(ll.hasloop()); //false
        // ll.printList(); //1->2->3->null



        //merge sort
        head = new Node(2);
        
        head.next = new Node(1);;
        head.next.next = new Node(3);
        ll.printList(); //2->1->3->null 
        ll.head = ll.mergeSort(ll.head);
        ll.printList(); //1->2->3->null
        //zigzag linkedlist
        ll.zigzag();
        ll.printList(); //1->3->2->null
     }
}







