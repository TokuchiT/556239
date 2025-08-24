package Collections;

import java.util.ArrayList;
import java.util.Iterator;

/*
iterator - повторитель - интерфейс

Метод hasNext(), который возвращает true при наличии следующего элемента.
Метод next(), который сдвигает указатель итератора на следующий элемент и
возвращает этот элемент в качестве результата. Если доступных элементов не
осталось – метод кидает исключение NoSuchElementException

При попытке вызвать метод next() после достижения конца списка, мы получим исключение NoSuchElementException.

c помощью iterator можно удалять элементы листа в отличии от foreach

Внутри foreach неявно используется itarator который проверяет не изменилась ли длина листа и если изменилась выбрасывается исключение
concurrent
 */

public class IteratorExample {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Zaur");
        list1.add("Oleg");
        list1.add("Gena");
        list1.add("Ivan");
        list1.add("Kolya");

        Iterator<String> iterator = list1.iterator();
        //с помощью объекта iterator мы можем пробежаться по элементам
        //нашего листа
        while (iterator.hasNext()) {
           // System.out.println(iterator.next());
            iterator.next();//получаем элемент
            iterator.remove();
        }
        String s = "awd";
        abc(s);
    }

    static public <T> T abc(T t) {
        return t;
    }
}


class T1 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Zaur");
        list1.add("Oleg");
        list1.add("Gena");
        list1.add("Ivan");
        list1.add("Kolya");
        for(String s: list1) {
            list1.remove(s);
        }
    }
}














