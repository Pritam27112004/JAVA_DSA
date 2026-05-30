//search in rotated sorted array ---- find the terget element index inside array
public class searchInRotatedSortedArray {
    public static int RotatedArray(int arr[],int target,int si,int ei){
        int mid = si + (ei-si)/2;
        //checking different case
        //base case
        if(si>ei){
            return -1;
        }
        //if target found at mid 
        if(arr[mid]==target){
            return mid;
        }
        //mid lie on line 1
        else if(arr[si]<=arr[mid]){
            //case a: left
            if(arr[si]<=target && target <= arr[mid]){
                //searching recursively
                return RotatedArray(arr,target,si,mid-1);
            }else{
                //case b:searching in right
                return RotatedArray(arr,target,mid+1,ei);
            }

        }
        //when mid lies on line 2
        else{
            //case a : searching in right side of line 2
            if(arr[mid]<= target && target<=arr[ei]){
                return RotatedArray(arr,target,mid+1,ei);
            }else{
                //searching in left of line 2
                return RotatedArray(arr,target,si,mid-1);
            }


        }
    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.print(RotatedArray(arr,target,0,arr.length-1));//4

    }
}