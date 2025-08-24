package Collections.ArrayLists;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrList {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("V");
        list.add("C");
        list.add("U");

        List<String> list1 = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("V");
        list.add("C");
        list.add("U");

        System.out.println(list.equals(list1));



    }
}

/*
ArrayList - класс,, наслденик интерфейса List,
 */
