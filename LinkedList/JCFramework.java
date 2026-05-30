import java.util.LinkedList; //Java collection frameork

public class JCFramework{

    public Node getMid(Node head){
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
          Node mid = getMid(head);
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
    public static void main(String[] args) {
        //create -- we can only store objects(Integer not int)
        // LinkedList<Integer> ll = new LinkedList<>();


        // //add
        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addFirst(0);
        // //0->1->2
        // System.out.println(ll); //[0, 1, 2] 
        // //remove
        // ll.removeLast(); 
        // ll.removeFirst();
        // System.out.println(ll); //[1]



        //merge sort
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addLast(6);
        ll.addLast(3);
        ll.addLast(9);
        ll.addLast(5);
        ll.addLast(2);
        System.out.println(ll);
        ll.head = ll.mergeSort(ll.head);
        System.out.println(ll);



  }
}