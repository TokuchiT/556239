package Collections;

import java.util.ArrayList;

public class ArrayListMethods {
    public static void main(String[] args) {
        ArrayList <String> aL1 = new ArrayList<>(30);
        aL1.add("Array");
        aL1.add("List");
        aL1.add("Maven");
        System.out.println(aL1);

        aL1.add(1, "Login");
        System.out.println(aL1);

        aL1.add(3, "Lock");
        //aL1.add(21,"WWW");

        aL1.set(3, aL1.get(3).toLowerCase());
        System.out.println(aL1);

//        for(String s: aL1) {
//            s.toUpperCase();
//        }

        for(int i = 0; i < aL1.size(); i+=1) {
            aL1.set(i, aL1.get(i).toUpperCase());
        }
        System.out.println(aL1);
//        System.out.println(aL1.get(1+1));
//
//        for(int i = 0; i < aL1.size(); i+=1) {
//            System.out.print(aL1.get(i) + " ");
//        }

        aL1.remove("List");
        aL1.remove(0);
        System.out.println(aL1);

        System.out.println("All");

        System.out.println("Ladno");

        System.out.println("Lili");

        System.out.println("lolololilp");

    }
}
