public class HeapSort{
    public void heapify(int i){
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
    public static void main(String args[]){
        int arr[] = {3,2,1,4,5};
    }
}