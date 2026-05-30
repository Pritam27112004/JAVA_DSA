//representing graph in different ways
import java.util.*;
public class graphRepresentation{
    //adjacency matrix representation

    public static void adjMatrix(int mat[][],int i,int j){
        mat[i][j] = 1;
        mat[j][i] = 1;
    }
    public static void printMatrix(int mat[][]){
        for(int i = 0;i<mat.length;i++){
            for(int j = 0;j<mat[i].length;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
    //adjecency list
    public static void adjList(List<List<Integer>> graph,int i,int j){
        graph.get(i).add(j);
        graph.get(j).add(i);
    }
    public static void printAdjList(List<List<Integer>> graph){
        for(int i = 0;i<graph.size();i++){
            System.out.print(i+" -> ");
            for(int j : graph.get(i)){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int V = 4;
        int mat[][] = new int[V][V];
        // 0-----1
        //      /\
        //     /  \
        //    3---- 2
        adjMatrix(mat,0,1);
        adjMatrix(mat,1,2);
        adjMatrix(mat,1,3);
        adjMatrix(mat,2,3);
        printMatrix(mat);
// 0 1 0 0 
// 1 0 1 1
// 0 1 0 1
// 0 1 1 0
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0;i<V;i++){
            graph.add(new ArrayList<>());
        }
        adjList(graph,0,1);
        adjList(graph,1,2);
        adjList(graph,1,3);
        adjList(graph,2,3);
        printAdjList(graph);
        //0 -> 1 
        //1 -> 0 2 3 
        //2 -> 1 3 
        //3 -> 1 2
      
    }
}
    