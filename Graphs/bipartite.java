import java.util.*;
public class bipartite{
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
    public static boolean isBipartite(ArrayList<Edge> graph[]){
        int col[] = new int[graph.length];
        for(int i = 0;i<col.length;i++){
            col[i] = -1; //initializing with no color
        }
        Queue<Integer> q = new LinkedList<>();
        //for multiple components graph call the bfs for all components
        for(int i = 0;i<graph.length;i++){
            if(col[i] == -1){
                q.add(i);
                col[i] = 0;
                while(!q.isEmpty()){
                    int cur = q.remove();
                    for(int j = 0;j<graph[cur].size();j++){
                        Edge e = graph[cur].get(j);
                        if(col[e.dest] == -1){
                            int nextCol = col[cur] == 1 ? 0 : 1;
                            col[e.dest] = nextCol;
                            q.add(e.dest);
                        }else if(col[e.dest] == col[cur]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public static void main(String args[]){

    //  0---------2
    //  |         |
    //  |         |
    //  |         |
    //  1         |
    //  |         |
    //  |         |
    //  |3-------4
     //total number of vertices = 5 >> size of array
     int v = 5;
     //int[] arr = new int[v];
     ArrayList<Edge>[] graph = new ArrayList[v]; //initially the arraylist is null >> initialise it with empty arraylist
     for(int i = 0;i<v;i++){
        graph[i] = new ArrayList<>();

     }
     //vertix 0
     graph[0].add(new Edge(0,1,1));
     graph[0].add(new Edge(0,2,1));
     //vertix 1
     graph[1].add(new Edge(1,0,1));
        graph[1].add(new Edge(1,3,1));
        //vertix 2
        graph[2].add(new Edge(2,0,1));
        graph[2].add(new Edge(2,4,1));
        //vertix 3
        graph[3].add(new Edge(3,1,1));
        graph[3].add(new Edge(3,4,1));
        //vertix 4
        graph[4].add(new Edge(4,2,1));
        graph[4].add(new Edge(4,3,1));
       
    System.out.println(isBipartite(graph)); //false


    }
}