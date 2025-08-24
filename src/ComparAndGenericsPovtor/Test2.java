package ComparAndGenericsPovtor;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Test2 {
    public static void main(String[] args) {
//        List list1 = new ArrayList();
//        list1.add("w");
//        list1.add(23);
//        list1.add(new Car());
//        //Collections.sort(list1);
//        System.out.println(list1);
//
//        for(Object obj:list1) {
//            System.out.println(obj);
//        }

//        List <String> list = new ArrayList<>();
//        list.add("W");
//        list.add("Q");
//        list.add("wad");
        //list.add(23); дженерики даруют типобезопасность, механизм когда мы не можем в лист одного типа данных добавить в другой


        List list1 = new ArrayList();
        list1.add("Wads");
        list1.add("awd");
        list1.add("ub");
        list1.add(23);

        for(Object obj:list1) {
            System.out.println(((String)obj).length());
        }

    }
}

class Car {}
