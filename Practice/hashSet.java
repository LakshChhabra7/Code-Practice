import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;

class Smartphone {
    String model;
    int price;
    Smartphone (String model, int price) {
        this.model = model;
        this.price = price;
    }
    public String toString() {
        return model + " " + price;
    }
}

public class hashSet {
    public static void main(String[] args) {

        //
        // HashSets
        //

        HashSet<Integer> set = new HashSet<Integer>(); 
        // collection of unique objects
        // no indexing = no order
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(2);

        for (int x: set) {
            System.out.print(x + " ");
        }
        System.out.println();

        //
        // Linked HashSets
        //

        LinkedHashSet<Smartphone> phones = new LinkedHashSet<Smartphone>();
        // maintains an order 
        phones.add(new Smartphone("apple", 20000)); 
        phones.add(new Smartphone("samsung", 30000)); 
        phones.add(new Smartphone("xiomi", 15000));
        phones.add(new Smartphone("apple", 20000)); 
        
        for (Smartphone x: phones) {
            System.out.println(x + " ");
        }

        //
        // converting HashSets to ArrayLists 
        //

        ArrayList<Integer> E = new ArrayList<>(set); //converted hashset to an arraylist
        System.out.println("hashset to array: " + E);   
        
        //
        // HashMaps
        //

        HashMap<Integer, String> map = new HashMap<>(); //set of key and value pairs (Dictionary)

        map.put(1, "One");
        map.put(2, "two");      //map.keySet()
        map.put(3, "three");    //map.values()
        map.put(4, "four");
        map.put(2, "Ninety Nice"); //takes the latest values

        for (Integer n: map.keySet()) {
            System.out.println(n + " " + map.get(n));
        }
        



    }    
}
