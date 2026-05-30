//binarry search
// public class practice {
//     public static int binarySearch(int arr[],int key){
//         int start = 0;
//         int end = arr.length - 1;
//         while(start<=end){
//             int mid = (start+end)/2; //find mid
//             //compare
//             if(arr[mid]==key){
//                 return mid;
//             }
//             if(arr[mid]<key){
//                 start = mid+1;
//             }
//             else{
//                 end = mid-1;
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5,5,9,11,22};
//         int key = 11;
         
//         System.out.println(binarySearch(arr,key));
//     }
// }

//reverse array
// public class practice {
//     public static int[] reverseArr(int arr[]){
//          //finding mid value
//          int start = 0;
//          int end = arr.length-1;
//          while(start<end){
//             int temp = arr[end];
//             arr[end] = arr[start];
//             arr[start] = temp;
//             start++;
//             end--;
//          }
//          return arr;

//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5};
//         reverseArr(arr);
//         for(int i =0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }


//pairs in array

// public class practice {
//     public static void pairsArr(int arr[]){
//        for(int i =0;i<arr.length;i++){
//         for(int j = i+1;j<arr.length;j++){
//             System.out.print("(" + arr[i] + "," + arr[j] + ")");
//         }
//         System.out.println();
//        }
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5,5,9,11,22};
//         pairsArr(arr);
//     }
// }

//subarray
// public class practice {
//     public static void subArr(int arr[]){

//        for(int i = 0;i<arr.length;i++){
//         for(int j = i;j<arr.length;j++){
//             for(int k = i;k<=j;k++){
//                 System.out.print(arr[k] + " ");
//             }
//             System.out.print(",");
//         }
//         System.out.println();
//        }
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5};
//         subArr(arr);
//     }
// }

// import java.util.Arrays;
// public class practice{
//     public static void main(String priyabrata[]){
//         int arr[ ] = {1,2,3,4,5};
//         System.out.println(arr);
//     }
//}
import java.util.*;
public class practice{
    static class Edge{
    int src;
    int dest;
    int  wt;
    public Edge(int s,int d,int w){
        this.src = s;
        this.dest = d;
        this.wt = w;
    }
}
   public static void bfs(ArrayList<Edge> graph[]){
       //step 1 >> create queue, create array of boolean value
       Queue<Integer> q = new LinkedList<>();
       boolean visit[] = new boolean[graph.length];
       q.add(0);
        //add the source;
        while(!q.isEmpty()){
            //check current 
            int cur = q.remove();
            if(!visit[cur]){
                System.out.print(cur+" ");
                visit[cur] = true;
                for(int i = 0;i<graph[cur].size();i++){
                    Edge e = graph[cur].get(i);
                    q.add(e.dest);
                }
            }
        }
   }
    public static void main(String args[]){
        // (0)------(1)
        //      1   /  \  1
        //        /    \
        //      (2)-----(3)-----(4)
        //           1       1
        int v = 5;
        //int[] arr = new int[];
        ArrayList<Edge>[] graph = new ArrayList[v];
        for(int i = 0;i<v;i++){
            graph[i] = new ArrayList<>();

        }
        graph[0].add(new Edge(0,1,1));
        graph[1].add(new Edge(1,0,1));
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,1));
        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,1));
        graph[3].add(new Edge(3,1,1));
        graph[3].add(new Edge(3,2,1));
        graph[3].add(new Edge(3,4,1));
        graph[4].add(new Edge(4,3,1));
        // for(int i = 0;i<graph[1].size();i++){
        //     Edge e = graph[1].get(i);
        //     System.out.print(e.dest+" ");
        // }
        bfs(graph);
    }
}

