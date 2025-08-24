package Collections;

import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class TreeMap1 {



    public static void main(String[] args) {
//        TreeMap<Double, Student3> treeMap = new TreeMap<>();



        Student3 st1 = new Student3(3, "Zaur");
        Student3 st2 = new Student3(1, "Ivan");
        Student3 st3 = new Student3(4, "Vlad");
        Student3 st4 = new Student3(3, "Mariya");
        Student3 st5 = new Student3(1, "Igor");
        //Student3 st6 = new Student3(1, "Igor");

        //TreeMap<Student3, Double> treeMap = new TreeMap<>();
        TreeMap<Student3, Double> treeMap = new TreeMap<>(new Student3(2, "awd"));

        treeMap.put(st1, 8.2);
        treeMap.put(st2, 8.9);
        treeMap.put(st3, 7.4);
        treeMap.put(st4, 9.0);
        treeMap.put(st5, 8.3);

        System.out.println(treeMap);
        System.out.println(treeMap.get(new Student3(3, "Zaur")));








//        treeMap.put(5.8, st1);
//        treeMap.put(6.4, st2);
//        treeMap.put(5.2, st3);
//        treeMap.put(7.1, st4);
//        treeMap.put(4.3, st5);
//        treeMap.put(7.3, st6);
//
//        System.out.println(treeMap);
//
////        System.out.println(treeMap.get(5.2));
////
////        treeMap.remove(7.3);
////        System.out.println(treeMap);
//
//        treeMap.descendingMap();
//        System.out.println(treeMap);
//
//        System.out.println(treeMap.descendingMap());
//
//        System.out.println(treeMap.tailMap(5.2, false));


    }
}


class Student3 implements Comparator<Student3>{
    int course;
    String name;

    Student3(int course, String name) {
        this.course = course;
        this.name = name;
    }
    @Override
    public int compare(Student3 st1, Student3 st2) {
        return st1.course - st2.course;
    }

//    public int compareTo(Student3 st) {
//        if(this.course != st.course) {
//            return this.name.compareTo(st.name);
//        }
//        return this.course - st.course;
//    }

//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Student3 student3 = (Student3) o;
//        return course == student3.course && Objects.equals(name, student3.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(course, name);
//    }

    @Override
    public String toString() {
        return "Student3{" +
                "course=" + course +
                ", name='" + name + '\'' +
                '}';
    }
}