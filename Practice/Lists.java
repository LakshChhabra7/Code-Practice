import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;

class Smartphone implements Comparable<Smartphone>{
    String model;
    int price;
    Smartphone (String model, int price) {
        this.model = model;
        this.price = price;
    }
    public String toString() {
        return model + " " + price;
    }
    public int compareTo(Smartphone s) { //abstract method of Comparable interface
        if (this.price > s.price) {
            return 1;
        } else {
            return -1;
        } // to compare the prices in smartphone class arraylist
    }
}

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



        ArrayList<Integer> x = new ArrayList<>();
        ArrayList<Integer> y = new ArrayList<>();
        x.add(3);
        x.add(1);
        x.add(2);
        x.add(4);

        y.add(10);
        y.add(20);
        y.add(30);

        System.out.println("original X: " + x);

        x.addAll(y); // all values of y goes in x
        y.addAll(x);


        Collections.sort(x); //function only for arrayLists
        System.out.println("sorted X: " + x);
        System.out.println("origin Y: " + y);
        x.clear();  
        System.out.println("cleared X: " + x);
        System.out.println(y.contains(-20));
        System.out.println(x.isEmpty());

        ArrayList<Smartphone> phones = new ArrayList<>();
        phones.add(new Smartphone("apple", 20000)); 
        phones.add(new Smartphone("samsung", 30000)); 
        phones.add(new Smartphone("xiomi", 15000));

        System.out.println("unsorted smartphones array: " + phones);

        Collections.sort(phones);
        System.out.println("sorted smartphones array: " + phones);
        
    }    
}
