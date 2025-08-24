package Collections;

import java.util.Vector;

/*
Vector - устаревший synchronized класс.
В основе которого лежит массив типа данных Object.
Не рекомендован для использования

synchronized:
ArrayList и LinkedList non-synchronized, то есть не предназначены для работы
в пногопоточных программах.
То есть не может быть такое что один пользователь добавляет элементы в лист, а
другой удаляет из него же элементы одновременно.

Vector же может быть использован для этого.
Он ставит блокировку одному пользователю до тех пор пока второй пользователь
не выполнит нужные операции.
В следствии этого методы Vector работают медленее чем методы ArrayList или
LinnkedList, при этом для работы с многопоточностью лучше выбирать
другие техники
Vector так же имеет множество старых методов, которых нет в других листах
 */
public class VectorExample {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();
        vector.add("White");
        vector.add("Black");
        vector.add("Green");
        vector.add("Yellow");
        System.out.println(vector);
        System.out.println(vector.get(0));
        System.out.println(vector.firstElement());
        System.out.println(vector.lastElement());
        vector.remove(2);
        System.out.println(vector);


    }
}

class Test12 {
    public static void main(String[] args) {

    }
}
