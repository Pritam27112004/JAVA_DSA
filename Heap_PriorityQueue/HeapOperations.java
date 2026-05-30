import java.util.*;
public class HeapOperations{
    //implementing heap using arraylist
    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();
        //declaring operatons
        public void add(int data){
            //new data is added at the last index of arraylist
            arr.add(data);
            int x = arr.size()-1; //index of last newly added element
            int parent = (x-1)/2; // parent index;
            while(x>0 && arr.get(parent)>arr.get(x)){
                //swapping parent and child
                int temp = arr.get(parent);
                arr.set(parent,arr.get(x));
                arr.set(x,temp);
                //moving up the heap
                x = parent; //updating the child index
                parent = (x-1)/2; //updating the parent index

            }


        }
        public int peek(){
            return arr.get(0);
        }
        //remove/delete from heap
        private void heapify(int i){
            int minIdx = i;
            int left = 2*i + 1;
            int right = 2*i+2;
            if(left<arr.size() && arr.get(minIdx) > arr.get(left)){
                minIdx = left;
            }
            if(right<arr.size() && arr.get(minIdx)>arr.get(right)){
                minIdx = right;
            }
            if(minIdx != i){
                //if  minimum, index changes -- then we swap
                int temp = arr.get(i);
                arr.set(i,arr.get(minIdx));
                arr.set(minIdx,temp);

                heapify(minIdx);
            }
        }
        public int remove(){
            int data = arr.get(0);//taking the element needed to be deleted
            //step 1 -- swap the first and last element of heap/array
            int temp = arr.get(0);
            arr.set(0,arr.get(arr.size()-1));
            arr.set(arr.size()-1,temp);

            //step 2 ---- delete last element
            arr.remove(arr.size()-1);

            //step 3 --- fix the heap >>> heapify
            
            heapify(0); //calling heapify function for root
            return data;


        }
        //checking weather the heap is empty or not
        public boolean isEmpty(){
            return arr.size() == 0;
        }
    }
    public static void main(String args[]){
        Heap h = new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);
        while(!h.isEmpty()){
            System.out.print(h.peek()+" "); //1 3 4 5  >>> the heap is automatically sorted
            h.remove();
        }

    }
}