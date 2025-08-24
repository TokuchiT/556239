package Collections;

import java.util.Comparator;
import java.util.LinkedHashMap;

public class LinkedHashMap1 {
    public static void main(String[] args) {
        Student4 st1 = new Student4(3, "Zaur");
        Student4 st2 = new Student4(1, "Ivan");
        Student4 st3 = new Student4(4, "Vlad");
        Student4 st4 = new Student4(3, "Mariya");
        Student4 st5 = new Student4(1, "Igor");

        LinkedHashMap<Double, Student4> lhm = new LinkedHashMap<>(12, 0.75f, true);

        lhm.put(7.26,st1);
        lhm.put(5.6,st2);
        lhm.put(9.6,st3);

        System.out.println(lhm);
        lhm.put(5.6,st2);
        System.out.println(lhm);
        lhm.put(null,st2);
        System.out.println(lhm);

    }
}


class Student4 implements Comparator<Student3> {
    int course;
    String name;

    Student4(int course, String name) {
        this.course = course;
        this.name = name;
    }
    @Override
    public int compare(Collections.Student3 st1, Collections.Student3 st2) {
        return st1.course - st2.course;
    }

    @Override
    public String toString() {
        return "Student3{" +
                "course=" + course +
                ", name='" + name + '\'' +
                '}';
    }
}