package ComparAndGenericsPovtor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;
/*
compareTo
Comparable
 */
public class Test1 {
    public static void main(String[] args) {
        List<Student> list1 = new ArrayList<>();
        Student st1 = new Student("Pavel", "Levin", 21);
        Student st2 = new Student("Gennady", "Bakin", 19);
        Student st3 = new Student("Mariya", "Golovina", 20);
        list1.add(st1);
        list1.add(st2);
        list1.add(st3);
//        System.out.println("Коллекция до сортировки");
//        System.out.println(list1);
//        System.out.println("Коллекция после сортировки");
//        Collections.sort(list1);
//        System.out.println(list1);

        System.out.println("Коллекция до сортировки");
        System.out.println(list1);
        System.out.println("Коллекция после сортировки");
        Collections.sort(list1, new Student("P", "{", 23));
        System.out.println(list1);

//        List<String> list1 = new ArrayList<>();
//        list1.add("C");
//        list1.add("C");
//        list1.add("A");
//        list1.add("D");
//        list1.add("R");
//        System.out.println("Коллекция до сортировки");
//        Collections.sort(list1);
//        System.out.println("Коллекция после сортировки");
//        System.out.println(list1);

    }
}

class Student implements Comparable<Student>, Comparator<Student>{
    String name;
    String surname;
    int age;


    public Student(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public int compareTo(Student st) {
        return this.name.compareTo(st.name);
    }

    public String toString() {
        return "Это студент по имени " + this.name + " " + this.surname + " и ему " + this.age + " лет!";
    }

    @Override
    public int compare(Student st1, Student st2) {
        return st2.name.compareTo(st1.name);
    }

}


//class StudentSravnitel implements Comparator<Student> {
//    @Override
//    public int compare(Student st1, Student st2) {
//        return st2.name.compareTo(st1.name);
//    }
//}










