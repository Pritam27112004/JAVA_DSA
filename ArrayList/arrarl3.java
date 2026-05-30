import java.util.ArrayList;
import java.util.Collections;
public class arrarl3 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(3);
        System.out.println(list);
        Collections.sort(list); //sorting in ascending order
        System.out.println(list);
        //[2, 1, 3]
        //[1, 2, 3]
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);//[3, 2, 1]
        



    }
}