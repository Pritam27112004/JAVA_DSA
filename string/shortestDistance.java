public class shortestDistance {
    public static float shortestDis(String str){
        int x = 0;
        int y =0;
        for(int i =0;i<str.length();i++){
            if(str.charAt(i) == 'N'){
                y++;
            }
            else if(str.charAt(i) == 'S'){
                y--;
            
            }
            else if(str.charAt(i) == 'E'){
                x++;
            }
            else if(str.charAt(i) == 'W'){
                x--;
            }
            else{
                System.out.println("Invalid character in string");
                return -1; 
            }
            
        }
        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2 + y2);//this function return double value
            
    }
    public static void main(String[] args) {
        String str = "WNEENESENNN";
        System.out.println("Shortest distance is: " + shortestDis(str));

    }
}