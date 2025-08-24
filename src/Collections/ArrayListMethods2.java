package Collections;

import java.util.ArrayList;

public class ArrayListMethods2 {
    public static void main(String[] args) {
        Student st1 = new Student("Kolya",'m', 21, 2, 4.3);
        Student st2 = new Student("Ivan",'m', 22, 3, 4.7);
        Student st3 = new Student("Elena",'f', 28, 6, 4.2);
        Student st4 = new Student("Petr",'m', 20, 2, 4.9);
        Student st5 = new Student("Mariya",'f', 23, 3, 4.5);

        ArrayList<Student> aL1 = new ArrayList<>();
        aL1.add(st1);
        aL1.add(st2);
        aL1.add(st3);
        aL1.add(st4);
        aL1.add(st5);

        System.out.println(aL1);
        aL1.remove(0);
        System.out.println(aL1);
        aL1.remove(st2);//Java ищет объект с помощью equals класса Student
        System.out.println(aL1);
    }
}

class Student {
    String name;
    char sex;
    int age;
    int course;
    double avgGrade;

    public Student(String name, char sex, int age, int course, double avgGrade) {
        this.name = name;
        this.sex = sex;
        this.age = age;
        this.course = course;
        this.avgGrade = avgGrade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", sex=" + sex +
                ", age=" + age +
                ", course=" + course +
                ", avgGrade=" + avgGrade +
                '}';
    }
}

interface Predicate<T> {
    boolean test(T t);
}