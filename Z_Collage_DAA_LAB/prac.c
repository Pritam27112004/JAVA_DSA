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
//         scanf("%d",&arr[i]);
//     }
//     merge(arr,0,n-1);
//     for(int i = 0;i<n;i++){
//         printf("%d ",arr[i]);
//     }
//     return 0;
// }


// #include<stdio.h>
// void swap(int arr[],int i,int j){
//     int temp = arr[i];
//     arr[i] = arr[j];
//     arr[j] = temp;
// }
// int pivot(int arr[],int si,int ei){
//     int piv = arr[ei];
//     int i = si-1;
//     for(int j = si;j<=ei-1;j++){
//         if(arr[j]<=piv){
//             i++;
//             swap(arr,i,j);
//         }
//     }
//     swap(arr,++i,ei);
//     return i;
// }
// void quick(int arr[],int si,int ei){
//     if(si>=ei)return;
//     int p = pivot(arr,si,ei);
//     quick(arr,si,p-1);
//     quick(arr,p+1,ei);
// }
// int main(){
//     int n;
//     printf("enter the size of the array \n");
//     scanf("%d",&n);
//     int arr[n];
//     printf("enter the array elements\n");
//     for(int i = 0;i<n;i++){
//         scanf("%d",&arr[i]);
//     }
//     quick(arr,0,n-1);
//     for(int i = 0;i<n;i++){
//         printf("%d ",arr[i]);
//     }
//     return 0;
// }

// #include<stdio.h>
// int zone(int wt[],int val[],int n,int capacity){
//     if(n == 0 || capacity==0)return 0;
//     if(wt[n-1]<=capacity){
//         int ans1 = val[n-1]+zone(wt,val,n-1,capacity-wt[n-1]);
//         int ans2 = zone(wt,val,n-1,capacity);
//         return ans1>ans2?ans1:ans2;
//     }
//     else {
//         return zone(wt,val,n-1,capacity);
//     }
// }
// int dpfunc(int wt[],int val[],int n,int c){
//     int dp[n+1][c+1];
//     for(int i = 0;i<n+1;i++){
//         for(int j = 0;j<c+1;j++){
//             if(i == 0 || j == 0)dp[i][j] = 0;
//         }
//     }
//     for(int i = 1;i<n+1;i++){
//         for(int j = 1;j<c+1;j++){
//             if(wt[i-1]<=j){
//               int ans1 = val[i-1]+dp[i-1][j-wt[i-1]];
//               int ans2 = dp[i-1][j];
//                 dp[i][j] = ans1>ans2?ans1:ans2;
//             }
//             else {
//                dp[i][j] = dp[i-1][j];
//           }
//         }
//     }
//     return dp[n][c];

// }
// int main(){
//     int n;
//     printf("enter the size of the array");
//     scanf("%d",&n);
//     int wt[n];
//     int val[n];
//     printf("enter the elements wt : ");
//     for(int i = 0;i<n;i++){
//         scanf("%d",&wt[i]);
//     }
//     printf("enter the elements val : ");
//     for(int i = 0;i<n;i++){
//         scanf("%d",&val[i]);
//     }

//     printf("%d",zone(wt,val,n,20));
//     printf("%d",dpfunc(wt,val,n,20));
// }

