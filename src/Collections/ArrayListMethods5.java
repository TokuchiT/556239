package Collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListMethods5 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Zaur");
        list1.add("Oleg");
        list1.add("Gena");
        list1.add("Ivan");
        list1.add("Kolya");
        System.out.println(list1);

        List<String> list2 = List.copyOf(list1);
        System.out.println(list2);
        //list2.add("awd");
        //List созданый при помощи метода Copy.of является неизменяемым
        //+ не может содержать значение null


        List<Integer> list = List.of(12, 3, 142, 3);
        System.out.println(list);
//        list.add(23231);
//        System.out.println(list);
        //List созданый при помощи метода List.of является неизменяемым
        //+ не может содержать значение null



//        Object array = list1.toArray();
//        String[] array2 = list1.toArray(new String[5]);

//        ArrayList<String> list2 = new ArrayList<>();
//        list2.add("Mariya");
//        list2.add("Ivan");
//        list2.add("Igor");
//
//        ArrayList<String> list3 = new ArrayList<>();
//        list3.add("Zaur");
//        list3.add("Oleg");
//        list3.add("Gena");
//        list3.add("Ivan");
//        list3.add("Kolya");
//
//        //list1.removeAll(list2);
//        //list1.retainAll(list2);
//       // System.out.println(list1);
//
//        System.out.println(list1.containsAll(list2));//false
//        System.out.println(list1.containsAll(list3));//true
//
//
//        ArrayList<String> list5 = new ArrayList<>();
//        list5.add("Zaur");
//        list5.add("Oleg");
//        list5.add("Gena");
//        list5.add("Ivan");
//        list5.add("Kolya");
//        list5.add("Elena");
//        list5.add("Serj");
//
//        List<String> l = list5.subList(1, 5);
//        System.out.println(l);
//
//        l.add("awd");
//        System.out.println(list5);
//        System.out.println(l);
//        System.out.println(list5);
//
//        //list5.clear();
//        //System.out.println(list5);
//        //sout.println(l);
//        list5 = null;
//        System.out.println(l);
//        //l - представитель(view) класса list5
//        //мы как бы говорим что хотим видеть элементы с 1 по 5
//        //нешего ArrayList с помощью его представления l
//
//        /*
//        Если мы будем вносить изменения через наш начальный List то в таком случае
//        мы уже не смождем обращаться к sub list, все изменения если нужно нужно делать через
//        него
//
//         */


    }
}
