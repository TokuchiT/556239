package Collections;

import java.util.HashSet;
import java.util.Set;

public class Set1 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Zaur");
        set.add("Zaur");
        set.add("Zaur");
        set.add("Oleg");
        set.add("Mariya");
        set.add("Igor");
        System.out.println(set);
        System.out.println(set);
        set.add(null);
        System.out.println(set);

        for(String s:set) {
            System.out.println(s);
        }

        set.remove(new String("Zaur"));
        System.out.println(set);

        System.out.println(set.size());
        System.out.println(set.isEmpty());
    }
}


class HashSetExample2 {
    public static void main(String[] args) {
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(5);
        set1.add(2);
        set1.add(3);
        set1.add(1);
        set1.add(8);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(7);
        set2.add(4);
        set2.add(3);
        set2.add(1);
        set2.add(8);

        //union объединение addAll
        HashSet<Integer> union = set1;
        union.addAll(set2);
        System.out.println(union);

        //intersect пересечение retainAll

        HashSet<Integer> intersect = set1;
        intersect.retainAll(set2);
        System.out.println(intersect);

        //substract разность removeAll

        HashSet<Integer> substract = set1;
        intersect.removeAll(set2);
        System.out.println(substract);




    }
}
