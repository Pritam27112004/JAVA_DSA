//performing dfs for directed graph to detect cycle
import java.util.*;
public class dfsDirectedCycle{
    static class Edge{
        int src;
        int dest;
        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
    public static boolean detectCycle(ArrayList<Edge>[] graph){
        boolean visit[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];
        for(int i = 0;i<graph.length;i++){
            if(!visit[i]){
                if(isCycleUtil(graph,i,visit,stack)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean isCycleUtil(ArrayList<Edge> graph[],int cur,boolean visit[],boolean stack[]){
        visit[cur] = true;
        stack[cur] = true;
        for(int i = 0;i<graph[cur].size();i++){
            Edge e = graph[cur].get(i);
            if(stack[e.dest]){
                return true;
            }
            if(!visit[e.dest] && isCycleUtil(graph,e.dest,visit,stack)){
                return true;
            }
        }
        stack[cur] = false;
        return false;
    }
    public static void main(String args[]){
        // 1---->0
        //      | /\
        //      |   \
        //      |   \
        //      \/   \
        //      2---->3
             int v = 4;
             ArrayList<Edge>[] graph = new ArrayList[v];
             for(int i = 0;i<v;i++){
                graph[i] = new ArrayList<>();

             }
            //  graph[0].add(new Edge(0,2));
            //     graph[1].add(new Edge(1,0));
            //     graph[2].add(new Edge(2,3));
            //     graph[3].add(new Edge(3,0));
            //     System.out.println(detectCycle(graph));//true
        // 1---->0
        //      | \
        //      |   \
        //      |   \
        //      \/   \/
        //      2---->3
                graph[0].add(new Edge(0,2));
                graph[0].add(new Edge(0,3));
                graph[1].add(new Edge(1,0));
                graph[2].add(new Edge(2,3));
                
                System.out.println(detectCycle(graph)); //false

    }
}