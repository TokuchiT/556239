package Collections;


import java.util.Set;
import java.util.TreeSet;

public class TreeSetEx1 {
    public static void main(String[] args) {
        Set<Integer> set1 = new TreeSet<>();
        set1.add(5);
        set1.add(2);
        set1.add(6);
        set1.add(2);
        set1.add(10);

        System.out.println(set1);
    }
}
