package Collections.Povtoreniye;

import java.util.*;

/*
ArrayList - коллекция, представляющая собой набор упорядоченных данных, которые могут повторяться и
содержать null. Имеет индексацию. В основе массив класса Object. Default capacity 10элементов.
Но при создании листа можно указать большее их количество.
Как только место выделенное под элементы закончилось будет создан новый массив
в него будут скопированы все значения из старого массива и выделено
еще определенное кол-во мест.
Метод equals перезаписан в ArrayList

LinledList - связанный список, представляет из себя как бы цепочку данных,
каждый элемент LinkedList имеет определенные данные а так же ссылки на следующие и
предыдущие элементы. Linked list известны первый элемент(голова, header)
и последний(хвост tail).
Чтобы добавить новый элемент

Vector - устаревший synchronized класс, в основе которого лежит массив
типа Object, им пользоваться не рекомендуется.
Поход на ArrayList, но в отличии от него может использоваться в многопоточныхх
программах. Данный класс имеет много устаревших функций.

synchronized



 */
public class ArrayList1 {

    public static void main(String[] args) {
        ArrayList list1 = new ArrayList();
        ArrayList<String> list2 = new ArrayList();
        ArrayList<String> list3 = new ArrayList<String>();
        ArrayList<String> list4 = new ArrayList<>();
        ArrayList<String> list5 = new ArrayList<>(45);

        ArrayList<String> list6 = new ArrayList<String>();
        list6.add("List");
        list6.add("Array");
        list6.add("Base");
        list6.add("Single");
        list6.add("Stack");
        ArrayList<String> list7 = new ArrayList<>(list6);

        LinkedList<String> l1 = new LinkedList<>();
        l1.add("A");

        Vector<Integer> v1 = new Vector<>();
        v1.add(233);
        v1.add(1241);
        v1.add(1);
        System.out.println(v1.lastElement());

        Collections.sort(v1);
        System.out.println(Collections.binarySearch(v1, 1241));



    }
}
