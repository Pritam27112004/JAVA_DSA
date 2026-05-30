// import java.util.*;
// public class bellmanFord{
//     static class Edge{
//         int src;
//         int dest;
//         int wt;
//         public Edge(int s,int d,int w){
//             this.src = s;
//             this.dest = d;
//             this.wt = w;
//         }
//     }
//     public static void shortestPath(ArrayList<Edge> graph[], int src){
//       //initialising the distance array
//        int[] dist = new int[graph.length];
//        for(int i = 0;i<graph.length;i++){
//         if(i != src){
//             dist[i] = Integer.MAX_VALUE;
//         }
//        }
//        dist[src] = 0;
//        //algo
//        for(int i = 0;i<graph.length-1;i++){
//            //edges
//            for(int j = 0;j<graph.length;j++){
//             for(int k = 0;k<graph[j].size();k++){
//                 Edge e = graph[j].get(k);
//                 //extractinng u,v,w
//                 int u = e.src;
//                 int v = e.dest;
//                 int wt = e.wt;
//                 //relaxation
//                 if(dist[u]!=Integer.MAX_VALUE && dist[u]+wt<dist[v]){
//                     dist[v] = dist[u]+wt;
//                 }
//             }
//            }
//        }
//         //printing the distances
//             for(int i = 0;i<dist.length;i++){
//                 System.out.println("Distance from source " + src + " to vertex " + i + " is " + dist[i]);
//         }
//     }
//     public static void main(String args[]){
//         int v = 5;
//         ArrayList<Edge>[] graph = new ArrayList[v];
//         for(int i = 0;i<v;i++){
//             graph[i] = new ArrayList<>();
//         }
//         graph[0].add(new Edge(0, 1, 2));
//         graph[0].add(new Edge(0, 2, 4));
//         graph[1].add(new Edge(1, 2, -4));
//         graph[2].add(new Edge(2, 3, 2));
//         graph[3].add(new Edge(3, 4, 4));
//         graph[4].add(new Edge(4, 1, -1));
//         int src = 0;
//         shortestPath(graph,src);

//     }
// }
// Distance from source 0 to vertex 0 is 0
// Distance from source 0 to vertex 1 is 2
// Distance from source 0 to vertex 2 is -2
// Distance from source 0 to vertex 3 is 0
// Distance from source 0 to vertex 4 is 4 


//modified --- graph information to make it more smaller code
import java.util.*;
public class bellmanFord{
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
    public static void shortestPath(ArrayList<Edge> graph, int src,int V){
      //initialising the distance array
       int[] dist = new int[V];
       for(int i = 0;i<V;i++){
        if(i != src){
            dist[i] = Integer.MAX_VALUE;
        }
       }
       dist[src] = 0;
       //algo
       for(int i = 0;i<V-1;i++){
           //edges
           for(int j = 0;j<V;j++){
                Edge e = graph.get(j);
                //extractinng u,v,w
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;
                //relaxation
                if(dist[u]!=Integer.MAX_VALUE && dist[u]+wt<dist[v]){
                    dist[v] = dist[u]+wt;
                }
            }
        }
        //printing the distances
            for(int i = 0;i<dist.length;i++){
                System.out.println("Distance from source " + src + " to vertex " + i + " is " + dist[i]);
        }
    }
    public static void main(String args[]){
        //storing the edges information in the form of arraylist
        ArrayList<Edge> graph = new ArrayList<>();
        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));
        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));
        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));
        int src = 0;
        int v = 5;
        shortestPath(graph,src,v);

    }
}
// Distance from source 0 to vertex 0 is 0
// Distance from source 0 to vertex 1 is 2
// Distance from source 0 to vertex 2 is -2
// Distance from source 0 to vertex 3 is 0
// Distance from source 0 to vertex 4 is 4