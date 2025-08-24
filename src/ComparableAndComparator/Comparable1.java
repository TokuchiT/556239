package ComparableAndComparator;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;



/*
Данные интерфейсы осуществляют сравнения объектов
сравнивают какой объект больше
а какой объект меньше
Помогает сортировать объекты в коллекции, массиве
 */

public abstract class Comparable1 {
    public abstract int compareTo(Employee o);
}

class Test1 {
    public static void main(String[] args) {
        List <String> list = new ArrayList<>();
        list.add("Zaur");
        list.add("Ivan");
        list.add("Mariya");
        Collections.sort(list);
        /*
        Будет произведена сортировка по естественному порядку.
        Для String это от А до Z
         */
        System.out.print(list);
    }
}
