package Collections;

import java.util.ArrayList;

public class ArrayListMethods3{
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Zaur");
        list1.add("Oleg");
        list1.add("Gena");
        System.out.println(list1);

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("!!!");
        list2.add("***");
        list2.add("---");
        System.out.println(list1);

        list1.addAll(list2);
        System.out.println(list1);

        list1.addAll(0, list2);
        System.out.println(list1);

        System.out.println(list1.indexOf(new String("Zaur")));
        System.out.println(list1.indexOf("awd"));

        System.out.println(list1.isEmpty());
        list1.clear();
        System.out.println(list1.isEmpty());

        list1.add("Zaur");
        list1.add("Oleg");
        list1.add("Gena");

        System.out.println(list1.contains("Zaur"));
        System.out.println(list1.contains("w"));

//        list1.clear();
//        System.out.println(list1);

//        ArrayList<Integer> list3 = new ArrayList<>();
//        list3.add(12);
//        list3.add(23);
//        list3.add(234);
//        System.out.println(list3);
//
//        list1.add(list3);


    }
}
