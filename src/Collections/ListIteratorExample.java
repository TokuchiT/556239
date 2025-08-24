package Collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/*
ListIterator - расширяет функционал простого iterator'a
используя его можно работать не только с последующим элементом, но
и с предыдущим
 */
public class ListIteratorExample {
    /*
    Задача:
    является ли строка полиндромом
    пример полиндрома: liil
     */
    public static void main(String[] args) {
        String s = "da ad";
        List<Character> list = new LinkedList<>();
        for(char ch:s.toCharArray()) {
            list.add(ch);
        }
        ListIterator<Character> iterator = list.listIterator();
        ListIterator<Character> reverseiterator = list.listIterator(list.size());
        boolean result = true;
        while(iterator.hasNext() && reverseiterator.hasPrevious()) {
            if(iterator.next() != reverseiterator.previous()) {
                result = false;
                break;
            }
        }
        System.out.println(result);

    }

}
