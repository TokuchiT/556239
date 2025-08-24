package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMethods4 {
    public static void main(String[] args) {
        StringBuilder sB1 = new StringBuilder("A");
        StringBuilder sB2 = new StringBuilder("B");
        StringBuilder sB3 = new StringBuilder("C");
        StringBuilder sB4 = new StringBuilder("D");

        StringBuilder [] array = {sB1, sB2, sB3, sB4};
        System.out.println(array[0]);
        List<StringBuilder> list = Arrays.asList(array);
        System.out.println(list);
        StringBuilder sb5 = new StringBuilder("E");
        //list.add(sb5);
        System.out.println(list);
        array[0].append("!!!");
        System.out.println(list);
        array[0] = new StringBuilder("Hallo");
        System.out.println(array[0]);
        System.out.println(list.get(0));
    }
}
