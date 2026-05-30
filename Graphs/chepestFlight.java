import java.util.*;
public class chepestFlight{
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
    static class Info{
        int v;
        int cost;
        int stops;
        public Info(int v,int c,int s){
            this.v = v;
            this.cost = c;
            this.stops = s;
        }
    }

    public static void createGraph(int flights[][],ArrayList<Edge> graph[]){
        for(int i = 0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
       for(int i = 0;i<flights.length;i++){
           int src =flights[i][0] ;
           int dest =flights[i][1] ;
           int wt =flights[i][2] ;
           Edge e = new Edge(src,dest,wt);
           graph[src].add(e);
       }
    }
    public static int chepestFl(int n,ArrayList<Edge> graph[],int s,int d,int k){
        int dist[] = new int[n];
        //initializing distance array
        for(int i = 0;i<n;i++){
            if(i!=s){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        Queue<Info> q = new LinkedList<>();
        //adding info of source
        q.add(new Info(s,0,0));
        while(!q.isEmpty()){
            //removing form queue
            Info cur = q.remove();
            //checking if stops > k --- break
            if(cur.stops>k){
                break;
            }
            //checking for neighbours
            for(int i = 0;i<graph[cur.v].size();i++){
                Edge e = graph[cur.v].get(i);
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;
                //relaxation step
                if(cur.cost + wt < dist[v]  && cur.stops<= k){
                    dist[v] = cur.cost + wt;
                    q.add(new Info(v,dist[v],cur.stops+1));
                }
            }
        }
        if(dist[d]==Integer.MAX_VALUE){
            return -1;
        }else{
            return dist[d];
        }



    }
    public static void main(String args[]){
    int n = 4;
    int flights [][] = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
    int s = 0;
    int d = 3;
    int k = 1;
     ArrayList<Edge> graph[] = new ArrayList[n];
     createGraph(flights,graph);
        System.out.println(chepestFl(n,graph,s,d,k));//700
    }
}