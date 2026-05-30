//performing topological sorting
import java.util.*;
public class topologicalSorting{
    static class Edge{
        int src;
        int dest;
        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
    public static void topologicalSortUtil(ArrayList<Edge> graph[], int cur, boolean visit[], Stack<Integer> stack){
        visit[cur] = true;
        for(int i = 0;i<graph[cur].size();i++){
            Edge e = graph[cur].get(i);
            if(!visit[e.dest]){
                topologicalSortUtil(graph, e.dest, visit, stack);
            }
        }
        stack.push(cur); 
    }
   public static void topologicalSortDFS(ArrayList<Edge> graph[]){
    boolean visit[] = new boolean[graph.length];
    Stack<Integer> stack = new Stack<>();
    for(int i = 0;i<graph.length;i++){
        if(!visit[i]){
            topologicalSortUtil(graph, i, visit, stack);
        }
    }
    //after getting the order lets print it
    while(!stack.isEmpty()){
        System.out.print(stack.pop() + " ");
    }
   }
   //topological sorting using bfs
   //1. calculating indegree array
   public static void inDegreeF(int inDegree[],ArrayList<Edge> graph[]){
    for(int i = 0;i<graph.length;i++){
        int v = i;
        for(int j = 0;j<graph[v].size();j++){
            Edge e = graph[v].get(j);
            inDegree[e.dest]++;
        }
    }
   }
   public static void topologicalSortBFS(ArrayList<Edge> graph[]){
    int[] inDegree = new int[graph.length];;
    inDegreeF(inDegree, graph);
    //2. creating queue
    Queue<Integer> q = new LinkedList<>();
    //3. adding to queue if element having indegree 0
    for(int i = 0;i<inDegree.length;i++){
        if(inDegree[i]==0){
            q.add(i);
        }
    }
    //bfs
    while(!q.isEmpty()){
        int cur = q.remove();
        System.out.print(cur + " ");
        for(int i = 0;i<graph[cur].size();i++){
            Edge e = graph[cur].get(i);
            inDegree[e.dest]--;
            if(inDegree[e.dest]==0){
                q.add(e.dest);
            }
        }
    }
   }



   
    public static void main(String args[]){
       
             int v = 6;
             ArrayList<Edge>[] graph = new ArrayList[v];
             for(int i = 0;i<v;i++){
                graph[i] = new ArrayList<>();

             }
                graph[2].add(new Edge(2,3));
                graph[3].add(new Edge(3,1));
                graph[4].add(new Edge(4,0));
                graph[4].add(new Edge(4,1));
                graph[5].add(new Edge(5,0));
                graph[5].add(new Edge(5,2));

                topologicalSortDFS(graph); //5 4 2 3 1 0 
                System.out.println();
                topologicalSortBFS(graph); //5 4 2 3 1 0

    }
}