import java.util.ArrayList;
import java.util.LinkedList;

public class Lists {
    public static void main(String[] args) {
        // normal Array:
        int arr[] = new int[10];
        arr[0] = 1;

        // predefined length, immutable

        ArrayList aL = new ArrayList();
        aL.add("Hello");    //it will show yellow because the variables 
        aL.add("10");       //aren't assigned any data type
        // this makes a mutable list of OBJECT Data Type

        ArrayList<String> aL1 = new ArrayList<String>();
        aL1.add("World");
        System.out.println(aL1.get(0));

        LinkedList<Integer> lL = new LinkedList<Integer>(); //no indexing in linked lists
        lL.add(5);
        lL.add(10);
        lL.add(15); 
        lL.push(20); //linked lists can work like stack 

        lL.offer(25); //works like queue too

        for(int x:lL) { //for each loop
            System.out.println(x);
        }
    }    
}
