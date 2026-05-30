import java.util.*;
public class intro{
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
    //breadth first search(bfs)
    public static void bfs(ArrayList<Edge>[] graph){
             Queue<Integer> q = new LinkedList<>();
             boolean visit[] = new boolean[graph.length];
             //step 1 >> add source in queue
             q.add(0);
             while(!q.isEmpty()){
                //step 2 >> remove from queue
                int cur = q.remove();
                //step 3>> visit and check if visited or not
                if(!visit[cur]){
                    //if not visited step 4>> add its neighbour in queue, print, and update in visit
                    System.out.print(cur+" ");
                    visit[cur] = true;
                    for(int i = 0;i<graph[cur].size();i++){
                        Edge e = graph[cur].get(i);
                        q.add(e.dest);
                    }
                }
             }
    }
    public static boolean hasPath(ArrayList<Edge>[] graph,int source,int destination,boolean visit[]){
          if(source == destination){
            return true;
          }
            visit[source] = true;
          for(int i = 0;i<graph[source].size();i++){
            Edge e = graph[source].get(i);
            if(!visit[e.destination] && hasPath(graph,e.destination,destination,visit)){
                return true;
            }
          }
          return false;
    }
    public static void dfs(ArrayList<Edge>[] graph,int cur,boolean visit[]){
        //first visit the current
        System.out.print(cur+" ");
        visit[cur] = true;
        //going for the neighbours
        for(int i = 0;i<graph[cur].size();i++){
            Edge e = graph[cur].get(i);
            if(!visit[e.dest]){
                dfs(graph,e.dest,visit);
            }
        }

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
        

        //printing 2' neighbours >> destination of each source of each edge
        for(int i = 0;i<graph[2].size();i++){
            Edge e = graph[2].get(i); // edge(src,dest,wt)
            System.out.println(e.dest); // 1 3 4+
        }


        //breadth first search
        bfs(graph); //0 1 2 3 4 

        //dfs
        dfs(graph,0,new boolean[v]); //0 1 2 3 4

        //has path
        System.out.println(hasPath(graph,0,4,new boolean[v])); //true
        
    }
}