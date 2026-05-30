import java.util.*;
public class rainWater {
    public static int maxStore(ArrayList<Integer> height){
        int max_water = 0;
        for(int i =0;i<height.size();i++){
            for(int j = i+1;j<height.size();j++){
                int ht = Math.min(height.get(i),height.get(j));
                int width = j-i;
                max_water = Math.max(max_water,ht*width);

            }
        }
        return max_water;

    }
    //using two pointer approach
    public static int maxStoreOptimised(ArrayList<Integer> height){
         int maxWater = 0;
         int lp = 0;
         int rp = height.size()-1;
        while(lp<rp){
         //calculating the water area
         int ht = Math.min(height.get(lp),height.get(rp));
         int width = rp - lp ;
         int currentWater = ht * width;
         maxWater = Math.max(maxWater,currentWater);

         


         //updating the pointer
         if(height.get(lp)<height.get(rp)){
            lp++;
         }else{
            rp--;
         }
    }
    return maxWater;
}
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);height.add(8);height.add(6);height.add(2);
        height.add(5);height.add(4);height.add(8);height.add(3);height.add(7);
        System.out.print(maxStoreOptimised(height)); //49


    }
}