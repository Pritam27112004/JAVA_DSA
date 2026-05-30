import java.util.*;
public class dijkstrasAlgo{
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
    //creating node and distance pair for getting out the shortest distance using priority queue
    static class Pair implements Comparable<Pair>{
        int n;
        int path;
        public Pair(int n, int d){
            this.n = n;
            this.path = d;
        }
        @Override
        public int compareTo(Pair p2){
            return this.path - p2.path; //ascending order
        }
    }
    public static void dijekstras(ArrayList<Edge> graph[], int src){
      //initialising the distance array
       int[] dist = new int[graph.length];
       for(int i = 0;i<graph.length;i++){
        if(i != src){
            dist[i] = Integer.MAX_VALUE;
        }
       }
       dist[src] = 0; 
       boolean visit[] = new boolean[graph.length]; //to track whether the node is visited or not
       //creating priority queue 
         PriorityQueue<Pair> pq = new PriorityQueue<>();
            pq.add(new Pair(src, 0)); //adding the source pair
            //goig for BFS
            while(!pq.isEmpty()){
                //remove the pair
                Pair cur = pq.remove();
                //check if the node is visited or not
                if(!visit[cur.n]){
                    //if not visited the visit it
                    visit[cur.n] = true;
                    //now lets update its neighbours distances
                    for(int i = 0;i<graph[cur.n].size();i++){
                        Edge e = graph[cur.n].get(i);
                        //etract the u and v and wt for the edge
                        int u = e.src;
                        int v = e.dest;
                        int wt = e.wt;
                        if(dist[u]+wt<dist[v]){
                            dist[v] = dist[u]+wt; //update distance from source to v
                            pq.add(new Pair(v, dist[v]));
                        }

                    }
                }
            }
            //printing the distances
            for(int i = 0;i<dist.length;i++){
                System.out.println("Distance from source " + src + " to vertex " + i + " is " + dist[i]);
            }
    }
    public static void main(String args[]){
        int v = 6;
        ArrayList<Edge>[] graph = new ArrayList[v];
        for(int i = 0;i<v;i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 7));
        graph[2].add(new Edge(2, 4, 3));
        graph[3].add(new Edge(3, 5, 1));
        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));
        int src = 0;
        dijekstras(graph,src);

    }
}
// Distance from source 0 to vertex 0 is 0
// Distance from source 0 to vertex 1 is 2
// Distance from source 0 to vertex 2 is 3
// Distance from source 0 to vertex 3 is 8
// Distance from source 0 to vertex 4 is 6
// Distance from source 0 to vertex 5 is 9