package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
Если метод equals был переопределен то нужно переопределить и hashcode
Некоторые коллекции используют хэширвание при поиске и сравнении

Хэширование - это преобразование с помощью метода hashCode любого объекта в int

Сравнение в hashmap происходит сначала с помощью hashcode а затем с помощью equals.
Именно поэтому два метода должны быть переопределены, т.к представим следующую ситуацию:

Мы написали класс Student переопредилили hashcode, теперь он при одних и тех же входных полях
он объекты с одинаковыми полями возвращает одно и тоже число. А метод equals не переопределили и для
него объекты с одинаковыми полями не равны, если они не ссылаются на один и тот же объект,
а значит полноценного сравнения в hashmap произведено не будет

Работа с hashmap в основном ведется через ключи, поэтому сначала желательно переопределить их
hashcode и equals
Объекты должны быть равны и по hashcode(то есть возвращать один и тот же int) и по equals
Часто в hashcode значения умножа.тся на простые  числа, например 7


Если согласно методу equals два объекта равны, то эти объекта должны возвращать одно и то
же значение по методу hashcode

Могутт быть равны по hashcode но не равны по equals
 */
public class HashMapEqualsHashcode {
    public static void main(String[] args) {
        Map<Student1, Double> list = new HashMap<>();

        Student1 st1 = new Student1("Zaur", "Tregulov", 3);
        Student1 st2 = new Student1("Mariya", "Ivanova", 4);
        Student1 st3 = new Student1("Sergey", "Feforov", 5);
        Student1 st4 = new Student1("Zaur", "www", 3);
        Student1 st5 = st1;
        list.put(st1, 4.93);
        list.put(st2, 4.62);
        list.put(st3, 4.23);

        System.out.println(list);

      boolean result = list.containsKey(st4);
       System.out.println(result);//false
      boolean result1 = list.containsKey(st5);
      System.out.println(result1);//true
        /*
        смотрим по ссылке, на какой объект ссылается наша переменная
         */

        System.out.println(st1.hashCode());
        System.out.println(st1.hashCode());
        System.out.println(st4.hashCode());
        System.out.println(st5.hashCode());

    }

}


class Student1 {
    String name;
    String surname;
    int course;

    public Student1(String name, String surname, int course) {
        this.name = name;
        this.surname = surname;
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", course=" + course +
                '}';
    }

    public boolean equals(Object o) {
        if(o instanceof Student1) {
            if( ((Student1)o).course == this.course && ((Student1)o).name.equals(this.name)) {
                return true;
            }
        }
        return false;
    }

   // @Override
//    public int hashCode() {
//        return course + name.length();
//    }  Не очень хорошая реалиация на абсолютно разные объекты метод может выдавать одно и то же число
    //например один объект:3 + Oleg(4) и 2 + Kolya(5)   - > 7




//    public int hashCode() {
//        return Objects.hash(name, course);//StringBuilder???
//    }
}
