import java.util.*;
public class cycle{
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int s,int d,int w){
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }
    public static boolean detectCycleDFS(ArrayList<Edge> graph[]){
       boolean visit[] = new boolean[graph.length];
       for(int i = 0;i<graph.length;i++){
        if(!visit[i]){
            if(detectCycleUtilDFS(graph,visit,i,-1)){
                 return true;  //if cycle exist in one of the parts
            }// for first element ,it dosent had any parent so its source is -1
        }
       }
       return false;
    }
    public static boolean detectCycleUtilDFS(ArrayList<Edge> graph[],boolean visit[],int current,int parent){
        //1. make it visited
        visit[current] = true;
        //2. call for its neighbours
        for(int i = 0;i<graph[current].size();i++){
            Edge e = graph[current].get(i);
            if(!visit[e.dest]){
                //case 3 
                 if(detectCycleUtilDFS(graph,visit,e.dest,current)){
                     return true;
                }
            } //case 1
            else if(visit[e.dest] && e.dest != parent){
                return true;
            }
            //case 2 >> do nothing >> continue
        }
        return false;
    }
    
    public static void main(String args[]){
//        (5)
//    0-------1
//           / \
//   (1)    /   \   (3)
//        /     \
//        2-------3
//        |   (1)
//    (2) |
//        |
//        |
//        4
     //total number of vertices = 5 >> size of array
     int v = 5;
     //int[] arr = new int[v];
     ArrayList<Edge>[] graph = new ArrayList[v]; //initially the arraylist is null >> initialise it with empty arraylist
     for(int i = 0;i<v;i++){
        graph[i] = new ArrayList<>();

     }
     //vertiex = 0
     graph[0].add(new Edge(0,1,5));

     //vertix = 1
     graph[1].add(new Edge(1,0,5));
     graph[1].add(new Edge(1,2,1));
     graph[1].add(new Edge(1,3,3));
     //vertix = 2
        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,1));
        graph[2].add(new Edge(2,4,2));
        //vertix = 3
        graph[3].add(new Edge(3,1,3));
        graph[3].add(new Edge(3,2,1));
        //vertix = 4
        graph[4].add(new Edge(4,2,2));
        System.out.println(detectCycleDFS(graph)); //true



    }
}