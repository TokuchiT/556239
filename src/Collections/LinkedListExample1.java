package Collections;

import java.util.LinkedList;

/*
Для решения разных задач могут подходить те или иные коллекции

Методы в linked лист такие же что и в ArrayList ведь они имплементируют
один интерфейс List

LinkedList(Связанный список):
А java он двусвязный(ссылки на следующий и предыдущий элементы)
Элементы LinkedList - это звенья одной цепочки.
Эти элементы хранят определенные данные а также ссылки на предыдущий и следующий
элементы

LinkedList имеет адрес головы и адрес хвоста
Java Реализует dovbly LinkedList

В чем плюс LinkedList:
Если мы хоти добавить в масиив элемент между другими элементами. то
элементы массива будут сдвигаться вправо
В то время как при использовании LinkedList объекты начнут менять ссылки

При remove элементы массива движутся влево
В LinkedList также меняются ссылки

LinkedList удобно использовать если мы будет часто дабавлять и удалять элементы.
Особенно если речь идет о элементах в начале и конце списка. Почему начало и конец?
Чтобы добавить на определенное место новый объект нужно до этого места еще дойти, до начала идти недалеко это точно быстрее
чем чем сдвигать все элементы ArrayLista от начала в конец
то есть пользоваться методами add remove

а ArrayList если мы будем часто обращаться к элементам
то есть часто использовать метод get

В то время как в ArrayList мы:

    проверяем, хватает ли места (при вставке)
    если не хватает — создаем новый массив и копируем туда данные (при вставке)
    удаляем/вставляем элемент, и сдвигаем все остальные элементы вправо/влево (в зависимости от типа операции). Причем сложность этого процесса сильно зависит от размера списка. Одно дело — скопировать/сдвинуть 10 элементов, и совсем другое — сделать то же самое с миллионом элементов.


Но на самом деле лучше использовать ArrayList

односвязный(ссылки на только на следующий(предыдущий) элементы)

Вся работа с ArrayList (по большому счету) сводится к работе с внутренним массивом.

Вся работа с LinkedList сводится к изменению ссылок.
 */
public class LinkedListExample1 {

    public static void main(String[] args) {
        Student2 st1 = new Student2("Georg", 3);
        Student2 st2 = new Student2("Nikolay", 2);
        Student2 st3 = new Student2("Elena", 1);
        Student2 st4 = new Student2("Petr", 4);
        Student2 st5 = new Student2("Mariya", 3);

        LinkedList<Student2> StudentLinkedList = new LinkedList<>();
        StudentLinkedList.add(st1);
        StudentLinkedList.add(st2);
        StudentLinkedList.add(st3);
        StudentLinkedList.add(st4);
        StudentLinkedList.add(st5);

        System.out.println("LinkedList= " + StudentLinkedList);

        System.out.println(StudentLinkedList.get(2));
        /*
        Чтобы достучаться до второго элемента, т.е до Елены,
        нам придется пройти путь Georg -> Nikolay.
        Таким образом если в нашем LinkedList миллионы элементов
        и мы хоти достучаться до 200.000 элемента, нам придеттся пройти
        путь по 200.000 элементам. Бегаем по ссылкам
         */
        System.out.println(StudentLinkedList.get(3));
        /*
        Путь от хвоста, потому что так быстрее
         */

        Student2 st6 = new Student2("Zaur", 4);
        Student2 st7 = new Student2("Igor", 3);
        StudentLinkedList.add(st6);
        System.out.println("LinkedList " + StudentLinkedList);
    }

}


class Student2 {
    String name;
    int course;

    public Student2(String name, int course) {
        this.name = name;
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student2{" +
                "name='" + name + '\'' +
                ", course=" + course +
                '}';
    }

}