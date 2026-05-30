public class trappingRainWater {
    public static int trappedWater(int height[]){
        int weidth = 1;
        //calculate left max boundary
        int LeftMax[]=new int[height.length];
        LeftMax[0]=height[0];
        for(int i =1;i<height.length;i++){
            LeftMax[i]=Math.max(height[i],LeftMax[i-1]);
        }
        //calculate right max boundary
        int RightMax[]=new int[height.length];
        RightMax[height.length-1]=height[height.length-1];
        for(int j = height.length-2;j>=0;j--){
            RightMax[j]=Math.max(height[j],RightMax[j+1]);
        } 
        //loop
        //min(left Max,right Max) = water level
        //trapped water =(water level - height[i]) * weidth
        int trappedwater = 0;
        for(int k =0; k<height.length;k++){
            int waterLevel = Math.min(LeftMax[k],RightMax[k]);
            trappedwater = trappedwater + ( waterLevel - height[k]) * weidth ;
        }
        return trappedwater ; 

    }
    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5};
        System.out.print(trappedWater(height));
    }
}