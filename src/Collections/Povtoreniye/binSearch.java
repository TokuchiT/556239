package Collections.Povtoreniye;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class binSearch {
    public static void main(String[] args) {

        Student st1 = new Student(21, "Ivan");
        Student st2 = new Student(20, "Zaur");
        Student st3 = new Student(24, "Dima");//
        Student st4 = new Student(21, "Vlad");
        Student st5 = new Student(23, "Kostya");

        List<Student> list = new ArrayList<>();
        list.add(st1);
        list.add(st2);
        list.add(st3);
        list.add(st4);
        list.add(st5);

        Collections.sort(list);
        System.out.println(Collections.binarySearch(list, new Student(21, "Vlad")));

    }
}


class Student implements Comparable<Student>{
    int age;
    String name;

    Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int compareTo(Student st) {
        if(this.age == st.age) {
            return this.name.compareTo(st.name);
        }
        return this.age - st.age;
    }

}
