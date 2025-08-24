package ComparableAndComparator;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.Predicate;


/*
Есть класс ученик.
У ученика есть атрибуты:
Имя
Фамилия
Возраст
Успеваемость(средняя оценка) 1 - 10

Сортировать по оценкам +
Заниматься этим должен классный руководитель

Так же написать метод реализующий сортировку учеников по росту на физкультуре +
Эти должен заниматься физкультурник

Метод сортировки по именам по убыванию +

Метод создающий список ученика в ArrayList из трех человек +

Метод изменяющий оценку ученика +

Фильтровать учеников в main по разным критериям
 */
public class Zadanie {}



class Student{
    String name;
    String surname;
    int age;
    int grade;
    int height;

    public Student(String name, String surname, int age, int grade, int height) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.grade = grade;
        this.height = height;
    }

    public static void Filter(List<Student> list, Predicate<Student> s) {
        for(Student st: list) {
            if(s.test(st)) {
                System.out.println(st);
            }
        }
    }

    public List<Student> ListThreeStudents(Supplier<Student> s) {
        List <Student> temp = new ArrayList<>();
        for(int i = 0; i < 3; i++) {
            temp.add(s.get());
        }
        return temp;
    }

    public static void changeGrade(Student st1, Consumer <Student> consumer) {
        consumer.accept(st1);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                ", grade=" + grade +
                ", height=" + height +
                '}';
    }

    public static void main(String[] args) {
        Student st1 = new Student("Pavel", "Ivanov", 12, 8, 171);
        Student st2 = new Student("Gosha", "Loktev", 11, 7, 168);
        Student st3 = new Student("Mariya", "Gurieva", 12, 9, 165);

        List <Student> list = new ArrayList<>();
        list.add(st1);
        list.add(st2);
        list.add(st3);

       // changeGrade(st1, st -> {st.grade = 23;});

        //Collections.sort(list, new nameDesc());
        //System.out.println(list);

        Filter(list, s -> s.grade > 8);



    }
}

abstract class Teacher implements Comparator<Student> {}

class ClassroomTeacher extends Teacher {
    @Override
    public int compare(Student st1, Student st2) {
        return st1.grade - st2.grade;
    }
}

class Fizruk extends Teacher {
    @Override
    public int compare(Student st1, Student st2) {
        return st1.height - st2.height;
    }
}

class nameDesc implements Comparator<Student> {
    public int compare(Student st1, Student st2) {
        if(st1.name.charAt(0) < st2.name.charAt(0)) {
            return 1;
        }
        else if(st1.name.charAt(0) > st2.name.charAt(0)) {
            return -1;
        }
        else {
            return 0;
        }
    }
}

