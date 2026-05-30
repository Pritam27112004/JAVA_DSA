import java.util.*;
public class prims{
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
    static class Pair implements Comparable<Pair>{
        int v;
        int cost;
        public Pair(int v,int c){
            this.v = v;
            this.cost = c;
        }
        @Override 
        public int compareTo(Pair p2){
            return this.cost - p2.cost; //min heap
        }
    }
    public static void MST(ArrayList<Edge>[] graph){
        boolean visit[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(0,0));
        int finalCost = 0;//total cost/total weight of mst
        while(!pq.isEmpty()){
            Pair cur = pq.remove();
            if(!visit[cur.v]){
                visit[cur.v] = true;
                finalCost += cur.cost;
                //adding the neighbours
                for(int i = 0;i<graph[cur.v].size();i++){
                    Edge e = graph[cur.v].get(i);
                    pq.add(new Pair(e.dest,e.wt));
                }
            }
        }
        System.out.println("Total cost of MST is: " + finalCost);

    }
    public static void main(String args[]){
        ArrayList<Edge> graph[] = new ArrayList[4];
        for(int i = 0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,2,15));
        graph[0].add(new Edge(0,3,30));
        graph[1].add(new Edge(1,0,10));
        graph[1].add(new Edge(1,3,40));
        graph[2].add(new Edge(2,0,15));
        graph[2].add(new Edge(2,3,50));
        graph[3].add(new Edge(3,0,30));
        graph[3].add(new Edge(3,1,40));
        graph[3].add(new Edge(3,2,50));
        MST(graph);
        //Total cost of MST is: 55

    }
}