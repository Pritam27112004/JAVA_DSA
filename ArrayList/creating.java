import java.util.ArrayList;
public class creating {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();
        //adding element to the arraylist
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        //System.out.println(list); //[1, 2, 3, 4]
        list.add(5);
        System.out.println(list); //[1, 2, 3, 4, 5]
        //adding element at an perticular index
        list.add(1,19);           
        System.out.println(list); //[1, 19, 2, 3, 4, 5] element at that position shifts
         //getting the element at a perticular index
         //int element = list.get(2);//here 2 is index
         //System.out.println(element); //3
         //remove element at a perticular index
         //list.remove(2); //deleting the element at second index
         //System.out.println(list); //[1, 2, 4, 5]
         //setting element at an index
         //list.set(2,10); // set(index,newelement)
         //System.out.println(list);//[1, 2, 10, 5]
         //contains element -- if element is present inside arraylist
         //System.out.println(list.contains(1)); //true
         //System.out.println(list.contains(11)); //false

    }
}