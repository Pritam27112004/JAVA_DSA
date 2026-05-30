//nearby cars
import java.util.*;
public class qs{
    static class Point implements Comparable<Point>{
        int x;
        int y;
        int disSq;
        public Point(int x, int y,int disSq){
            this.x = x;
            this.y = y;
            this.disSq = disSq;
        }
        @Override
        public int compareTo(Point p2){
            return this.disSq - p2.disSq;  //accending order sorting
        }
    }
    public static void main(String args[]){
        int pts[][] = {{3,4},{2,5},{1,6}};
        int k = 2;
        PriorityQueue<Point> pq = new PriorityQueue<>();
        for(int i = 0;i<pts.length;i++){
            int disSq = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];
            pq.add(new Point(pts[i][0],pts[i][1],disSq));

        }
        //nearby k elements
        for(int i = 0;i<k;i++){
            System.out.println(pq.peek().x+","+pq.peek().y);
            pq.remove();
        }

    }
}