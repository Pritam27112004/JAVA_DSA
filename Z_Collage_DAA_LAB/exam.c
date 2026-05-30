// //fractional knapstack
// #include <stdio.h>

// int main() {
//     int n, capacity;

//     printf("Enter number of items: ");
//     scanf("%d", &n);

//     float profit[n], weight[n], ratio[n];

//     printf("Enter profits:\n");
//     for(int i = 0; i < n; i++) {
//         scanf("%f", &profit[i]);
//     }

//     printf("Enter weights:\n");
//     for(int i = 0; i < n; i++) {
//         scanf("%f", &weight[i]);
//     }

//     printf("Enter capacity of knapsack: ");
//     scanf("%d", &capacity);

//     // Calculate ratio
//     for(int i = 0; i < n; i++) {
//         ratio[i] = profit[i] / weight[i];
//     }

//     // Bubble sort (descending ratio)
//     for(int i = 0; i < n - 1; i++) {
//         for(int j = 0; j < n - i - 1; j++) {
//             if(ratio[j] < ratio[j + 1]) {
//                 // swap ratio
//                 float temp = ratio[j];
//                 ratio[j] = ratio[j + 1];
//                 ratio[j + 1] = temp;

//                 // swap profit
//                 temp = profit[j];
//                 profit[j] = profit[j + 1];
//                 profit[j + 1] = temp;

//                 // swap weight
//                 temp = weight[j];
//                 weight[j] = weight[j + 1];
//                 weight[j + 1] = temp;
//             }
//         }
//     }

//     float totalProfit = 0.0;

//     // Greedy selection
//     for(int i = 0; i < n; i++) {
//         if(weight[i] <= capacity) {
//             totalProfit += profit[i];
//             capacity -= weight[i];
//         } else {
//             totalProfit += ratio[i] * capacity;
//             break;
//         }
//     }

//     printf("Maximum Profit = %.2f\n", totalProfit);

//     return 0;
// }



// //job scheduling
// #include <stdio.h>

// int main() {
//     int n;

//     printf("Enter number of jobs: ");
//     scanf("%d", &n);

//     int profit[n], deadline[n];

//     printf("Enter profits:\n");
//     for(int i = 0; i < n; i++) {
//         scanf("%d", &profit[i]);
//     }

//     printf("Enter deadlines:\n");
//     for(int i = 0; i < n; i++) {
//         scanf("%d", &deadline[i]);
//     }

//     // Step 1: Sort jobs by profit (descending)
//     for(int i = 0; i < n - 1; i++) {
//         for(int j = 0; j < n - i - 1; j++) {
//             if(profit[j] < profit[j + 1]) {
//                 // swap profit
//                 int temp = profit[j];
//                 profit[j] = profit[j + 1];
//                 profit[j + 1] = temp;

//                 // swap deadline
//                 temp = deadline[j];
//                 deadline[j] = deadline[j + 1];
//                 deadline[j + 1] = temp;
//             }
//         }
//     }

//     // Step 2: Find maximum deadline
//     int maxDeadline = 0;
//     for(int i = 0; i < n; i++) {
//         if(deadline[i] > maxDeadline)
//             maxDeadline = deadline[i];
//     }

//     // Step 3: Create slot array
//     int slot[maxDeadline];
//     for(int i = 0; i < maxDeadline; i++) {
//         slot[i] = -1; // -1 means empty
//     }

//     int totalProfit = 0;

//     // Step 4: Assign jobs
//     for(int i = 0; i < n; i++) {
//         for(int j = deadline[i] - 1; j >= 0; j--) {
//             if(slot[j] == -1) {
//                 slot[j] = i; // store job index
//                 totalProfit += profit[i];
//                 break;
//             }
//         }
//     }

//     // Step 5: Print result
//     printf("\nSelected Jobs (by index): ");
//     for(int i = 0; i < maxDeadline; i++) {
//         if(slot[i] != -1)
//             printf("%d ", slot[i]);
//     }

//     printf("\nMaximum Profit = %d\n", totalProfit);

//     return 0;
// }

// //n queen 
// //checking the safe place 
// public class queens {
//     public static boolean isSafe(char board[][],int row, int col){
//         //vertically up
//         for(int i = row-1;i>=0;i--){
//             if(board[i][col] == 'Q'){
//                 return false;
//             }
//         }

//         //diagonal left up
//         for(int i = row-1,j=col-1;i>=0 && j>=0;i--,j--){
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }

//         //diagonal right up
//         for(int i = row-1,  j=col+1 ; i>=0 && j<board.length; i-- , j++ ){
//             if(board[i][j]=='Q'){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void nQueens(char board[][],int row){
//        //base case 
//        if(row == board.length){ 
//         count++;
//         printBoard(board);
//         return ;
//        }

//        //column loop
       
//          for(int j =0 ;j<board.length;j++){
//             if(isSafe(board,row,j)){
//             board[row][j] = 'Q'; //occupying the row
//             nQueens(board,row+1); //calling the function for next row
//             board[row][j] = '.'; //backtracking
//             }
// }

// // . Q . . 
// // . . . Q 
// // Q . . . 
// // . . Q . 

// // . . Q . 
// // Q . . . 
// // . . . Q 
// // . Q . .

// }
//     public static void printBoard(char board[][]){
//         for(int i = 0;i<board.length;i++){
//             for(int j =0;j<board.length;j++){
//                 System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }
     
//     //to count total number of ways , lets initiate a static variable
//     public static int count = 0;

//     public static void main(String[] args) {
//         int n = 4;
//         char board[][] = new char[n][n];
//         //inetialize
//         for(int i = 0;i<n;i++){
//             for(int j =0 ;j<n;j++){
//             board[i][j] = '.';
//             }
//         }
//      nQueens(board,0);
//      System.out.println("Total number of ways = "+count);
//     }
// }

// //mcm - recursion
// // i = 1;
// // j = n-1;
// int MCM(int arr[],int i,int j){
//         if(i == j) return 0;
//         int ans = Integer.MAX_VALUE;
//         for(int k = i;k<=j-1;k++){
//             int cost1 = MCM(arr,i,k);
//             int cost2 = MCM(arr,k+1,j);
//             int cost3 = arr[i-1]*arr[k]*arr[j];
//             int finalCost = cost1 + cost2 + cost3;
//             ans = Math.min(ans,finalCost);

//         }
//         return ans;
//     }


// #include<stdio.h>
// void mergeSort(int arr[],int si,int mid,int ei){
//     int i = si;
//     int j = mid+1;
//     int temp[ei-si+1];
//     int k = 0;
//     while(i<=mid && j<=ei){
//         if(arr[i]<=arr[j]){
//             temp[k++] = arr[i];
//             i++;
//         }else{
//             temp[k++] = arr[j];
//            j++;
//         }
//     }
//     while(i<=mid){
//         temp[k++] = arr[i++];
//     }
//     while(j<=ei){
//         temp[k++] = arr[j++];
//     }
//     int p = 0;
//     while(p<=ei-si){
//         arr[si+p] = temp[p];
//         p++;
//     }
// }
// void merge(int arr[],int si,int ei){
//     if(si>=ei)return;
//     int mid = si+(ei-si)/2;
//     merge(arr,si,mid);
//     merge(arr,mid+1,ei);
//     mergeSort(arr,si,mid,ei);

// }
// int main(){
//     int n;
//     printf("enter the size of the array \n");
//     scanf("%d",&n);
//     int arr[n];
//     printf("enter the array elements\n");
//     for(int i = 0;i<n;i++){
//         scanf("%d\n",&arr[i]);
//     }
//     merge(arr,0,n-1);
//     for(int i = 0;i<n;i++){
//         printf("%d ",arr[i]);
//     }
//     return 0;
// }

// public static int MCM(int arr[],int i,int j){
//         if(i == j) return 0;
//         int ans = Integer.MAX_VALUE;
//         for(int k = i;k<=j-1;k++){
//             int cost1 = MCM(arr,i,k);
//             int cost2 = MCM(arr,k+1,j);
//             int cost3 = arr[i-1]*arr[k]*arr[j];
//             int finalCost = cost1 + cost2 + cost3;
//             ans = Math.min(ans,finalCost);

//         }
//         return ans;
//     }


//nqueen

// #include<stdio.h>
// int isSafe(int n, char board[n][n], int row, int col){

//     // check column
//     for(int i = 0; i < row; i++){
//         if(board[i][col] == 'Q') return 0;
//     }

//     // check left diagonal
//     for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--){
//         if(board[i][j] == 'Q') return 0;
//     }

//     // check right diagonal
//     for(int i = row-1, j = col+1; i >= 0 && j < n; i--, j++){
//         if(board[i][j] == 'Q') return 0;
//     }

//     return 1;
// }
// void printBoa(int n,char board[n][n]){
//     for(int i = 0;i<n;i++){
//         for(int j = 0;j<n;j++){
//             printf("%c",board[i][j]);
//         }
//         printf("\n");
//     }
// }
// void nqueen(int n,char board[n][n],int row){
//     if(row == n){
//         printBoa(n,board);
//         return;
//     }
//     for(int j = 0;j<n;j++){
//         if(isSafe(n,board,row,j)){
//             board[row][j] = 'Q';
//             nqueen(n,board,row+1);
//             board[row][j] = '.';
//         }
//     }
// }
// int main(){
//     int n = 4;
//     char board[n][n];
//     for(int i = 0;i<n;i++){
//         for(int j = 0;j<n;j++){
//             board[i][j] = '.';
//         }
//     }
//     nqueen(n,board,0);
//     return 0;
// }

// //dfs
// #include<stdio.h>
// void dfs(int n,int graph[n][n],int cur,int visit[n]){
//    printf("%d",cur);
//    visit[cur] = 1;
//    for(int i = 0;i<n;i++){
//     if(graph[cur][i]==1 && !visit[i]){
//         dfs(n,graph,i,visit);
//     }
//    }
// }
// int main(){
//     int n = 4;
//     int graph[n][n];
//     int visit[n];
//     for(int i = 0;i<n;i++){
//         for(int j = 0;j<n;j++){
//             graph[i][j] = 0;
//         }
//         visit[i] = 0;
//     }
//     graph[0][1] = 1;
//     graph[0][2] = 1;

//     graph[1][0] = 1;
//     graph[1][3] = 1;

//     graph[2][0] = 1;

//     graph[3][1] = 1;
//     dfs(n,graph,0,visit);
//     return 0;
// }

// #include<stdio.h>
// #include<stdbool.h>
// #define MAX 100
// int front = -1;
// int rare = -1;
// int queue[MAX];
// int dequeue(){
//     int p = queue[front];
//     front++;
//     return p;
// }
// void enqueue(int x){
//     if(front == -1 && rare == -1){
//         front++;
//         rare++;
//     }else{
//         rare++;
//     }
//     queue[rare] = x;
// }
// bool isEmpty(){
//     return front>rare;
// }
// void bfs(int n,int graph[n][n],int cur,int visit[]){
//     enqueue(cur);
//     while(!isEmpty()){
//         int p = dequeue();
//         if(!visit[p]){
//             printf("%d",p);
//             visit[p] = 1;
//             for(int i = 0;i<n;i++){
//                 if(graph[p][i]!=0){
//                    enqueue(i);
//                 }
//             }
//         }
//     }
// }
// int main(){
//     int n = 4;
//     int graph[n][n];
//     int visit[n];
//     for(int i = 0;i<n;i++){
//         for(int j = 0;j<n;j++){
//             graph[i][j] = 0;
//         }
//         visit[i] = 0;
//     }
//     graph[0][1] = 1;
//     graph[0][2] = 1;

//     graph[1][0] = 1;
//     graph[1][3] = 1;

//     graph[2][0] = 1;

//     graph[3][1] = 1;
//     bfs(n,graph,0,visit);

//     return 0;
// }







#include <stdio.h>
#define V 5
#define INF 1000000000
void bellmanFord(int graph[V][V], int source) {
    int dist[V];
    // Step 1: Initialize distances
    for (int i = 0; i < V; i++) {
        dist[i] = INF;
    }
    dist[source] = 0;
    // Step 2: Relax edges V-1 times
    for (int k = 1; k <= V - 1; k++) {
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (graph[i][j] != INF && dist[i] != INF) {
                    if (dist[i] + graph[i][j] < dist[j]) {
                        dist[j] = dist[i] + graph[i][j];
                    }
                }
            }
        }
    }
    // Step 4: Print distances
    printf("Vertex\tDistance from Source\n");
    for (int i = 0; i < V; i++) {
        printf("%d\t%d\n", i, dist[i]);
    }
}
int main() {
    int graph[V][V];

    // Initialize with INF
    for(int i = 0; i < V; i++){
        for(int j = 0; j < V; j++){
            graph[i][j] = INF;
        }
    }
    // Distance to itself = 0
    for(int i = 0; i < V; i++){
        graph[i][i] = 0;
    }

    // Your edges
    graph[0][1] = 2;
    graph[0][2] = 4;
    graph[1][4] = -4;
    graph[2][3] = 2;
    graph[3][4] = 4;
    graph[4][1] = -11;

    bellmanFord(graph, 0);

    return 0;
}







//priority queue
#include <stdio.h>

#define MAX 100

int pq[MAX];
int size = 0;

// Insert element
void insert(int value) {
    if (size == MAX) {
        printf("Queue Overflow\n");
        return;
    }
    pq[size++] = value;
}

// Find index of minimum element
int findMinIndex() {
    if (size == 0) return -1;

    int minIndex = 0;
    for (int i = 1; i < size; i++) {
        if (pq[i] < pq[minIndex]) {
            minIndex = i;
        }
    }
    return minIndex;
}

// Delete minimum element
int deleteMin() {
    if (size == 0) {
        printf("Queue Underflow\n");
        return -1;
    }

    int minIndex = findMinIndex();
    int minValue = pq[minIndex];

    // Shift elements left
    for (int i = minIndex; i < size - 1; i++) {
        pq[i] = pq[i + 1];
    }

    size--;
    return minValue;
}

// Peek minimum element
int peek() {
    int minIndex = findMinIndex();
    if (minIndex == -1) return -1;
    return pq[minIndex];
}

// Display queue
void display() {
    for (int i = 0; i < size; i++) {
        printf("%d ", pq[i]);
    }
    printf("\n");
}

// Main function
int main() {
    insert(40);
    insert(10);
    insert(30);
    insert(20);

    printf("Queue: ");
    display();

    printf("Min element: %d\n", peek());

    printf("Deleted: %d\n", deleteMin());

    printf("Queue after deletion: ");
    display();

    return 0;
}