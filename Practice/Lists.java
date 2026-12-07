import java.util.ArrayList;
import java.util.LinkedList;

public class Lists {
    public static void main(String[] args) {
        // normal Array:
        int arr[] = new int[10];
        arr[0] = 1;

        // predefined length, immutable

        ArrayList aL = new ArrayList();
        aL.add("Hello");
        aL.add("10");
        // this makes a mutable list of OBJECT Data Type

        ArrayList<String> aL1 = new ArrayList<String>();
        aL1.add("World");
        System.out.println(aL1.get(0));

        LinkedList<Integer> lL = new LinkedList<Integer>();
        lL.add(5);
        lL.add(10);
        lL.add(15);

        for(int x:lL) { //for each loop
            System.out.println(x);
        }
    }    
}
