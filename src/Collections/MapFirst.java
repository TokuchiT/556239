package Collections;
/*
Интерфейс Map

                                  Map(интерфейс)
                         /             |                        \
                     HashMap         SortedMap(интерфейс)     HashTable
                       /                |
                 LinkedHashMap       NavigableMap(интерфейс)
                                        |
                                     TreeMap

Map - коллекция, элементами которой являются пары ключ-значение

HashMap - коллекция, элементами которой являются пары ключ/значение.
HashMap не запоминает порядок добавления элементов. Его методы работают оченьэ
быстро. Данная коллекция не является упорядоченной

Ключи элементов должны быть уникальными. Ключ может быть null.
Значения элементов могут повторяться. Значения могут быть null

При выводе Map данные будутт расположены в разноброс

Если мы добавляем в hashmap элемент с ключом, который уже есть в hashmap
ключ остается, а его значение перезаписывается

put - добавляет элементы в hashmap
putIfAbsent - добавляет элемент в hashmap если его там еще нет(смотрит по
значению)
get(key) - возвращает элемент hashMap по ключу, а если такого ключа нет
возвращает null
remove(key)
containsValue - проверяет есть ли значение в массива
containsKey - проверяет есть ли ключ в массива
keySet - возвращает множество всех ключей
values - возвращает множество значений
entrySet -
 */

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class MapFirst {

}

class HashMapEx1 {
    //Пусть нам нужно хранить пару:
    //ключ - id паспорта
    //значение - фамилия человека
    public static void main(String[] args) {
        Map<Integer, String> map1 = new HashMap<>();
        map1.put(1000, "Zaur");//2341=Ivan
        map1.put(2341, "Ivan");
        map1.put(5432, "Nikolay");
        map1.put(7564, "Petr");
        map1.put(213132, "Oleg");
        map1.put(8335, "Oleg");
        map1.put(8335, "Oleg");
        map1.put(7564, "Gena");
        map1.put(null, "WWW");
        map1.put(1123, null);
        map1.putIfAbsent(11111111, "Oleg");
        System.out.println(map1.get(756444444));
        //map1.remove(null);
        System.out.println(map1);
        System.out.println(map1.containsValue("Gena"));
        System.out.println(map1.containsKey(4324241));
        System.out.println(map1.containsKey(7564));
        System.out.println(map1.keySet());
        System.out.println(map1.values());

        for(Map.Entry<Integer, String> entry:map1.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}















