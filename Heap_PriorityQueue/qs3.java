import java.util.*;
public class qs3{
    static class Row implements Comparable<Row>{
        int soldiersCount;
        int index;
        public Row(int s,int i){
            this.soldiersCount = s;
            this.index = i;
        }
        @Override
        public int compareTo(Row r2){
            //if soldiers count is same then sort on tyhe basis of index else sort on the basis of soldiers count
            if(this.soldiersCount == r2.soldiersCount){
                return this.index-r2.index;
            }else{
                return this.soldiersCount - r2.soldiersCount;
            }
        }
    }
    public static void main(String args[]){
        int army[][]={
            {1,0,0,0},
            {1,1,1,1},
            {1,0,0,0},
            {1,0,0,0}
        };
        int k =2;
        PriorityQueue<Row> pq = new PriorityQueue<>();
        for(int i = 0;i<army.length;i++){
            int count = 0;
            for(int j = 0;j<army.length;j++){
                if(army[i][j]==1){
                    count++;
                }
            }
            pq.add(new Row(count,i));
        }
        for(int i = 0;i<k;i++){
            System.out.println(pq.peek().soldiersCount+","+pq.peek().index);
            pq.remove();
        }

    }
}