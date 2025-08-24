package ComparableAndComparator;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Comparator;
//import java.util.List;
//
public class Test3 {
//    public static void main(String[] args) {
//        Student st1 = new Student("Pavel", 4,170);
//        Student st2 = new Student("Pavel", 2, 182);
//        Student st3 = new Student("Pavel", 3,169);
//        Student st4 = new Student("Pavel", 5,173);
//
//        List <Student> st = new ArrayList<>();
//        st.add(st1);
//        st.add(st2);
//        st.add(st3);
//        st.add(st4);
//
//        Collections.sort(st, new ClassroomTeacher());
//        System.out.println(st + "Список на конкурс");
//        System.out.println("------------------------------");
//        List <Student> st21 = new ArrayList<>();
//        st21.add(st1);
//        st21.add(st2);
//        st21.add(st3);
//        st21.add(st4);
//        Collections.sort(st21, new PhysicalEducationTeacher());
//        System.out.println(st21);
//    }
}
//
///*
//Есть класс ученик.
//У ученика есть атрибуты:
//Имя
//Фамилия
//Возраст
//Успеваемость(средняя оценка)
//
//Скоро будет проходить конкурс школ и нужно отсортировать учеников от менее для него пригодных до более пригодных
//Сортировать по оценкам
//Сделать сортировку так, чтобы учитель смог отправить на конкурс наиболее подходящего ребенка
//Заниматься этим должен классный руководитель
//
//Так же написать метод реализующий сортировку учеников по росту на физкультуре
//Эти должен заниматься физкультурник
//
//Так как сортировку производит учитель в соответсвии со своими потребностями, будет использовать Comparator
// */
//
//
//class Student{
//    String name;
//    int grade;
//    int height;
//
//    public Student(String name, int grade, int height) {
//        this.name = name;
//        this.grade = grade;
//        this.height = height;
//    }
//
//    public Student(int grade, String name, int height) {
//        this.grade = grade;
//        this.name = name;
//        this.height = height;
//    }
//
//    @Override
//    public String toString() {
//        return "Student{" +
//                "name='" + name + '\'' +
//                ", grade=" + grade +
//                ", height=" + height +
//                '}';
//    }
//}
//
//abstract class Teacher implements Comparator<Student> {}
//
//class ClassroomTeacher extends Teacher{
//    @Override
//    public int compare(Student st1, Student st2){
//        return st1.grade - st2.grade;
//    }
//}
//
//class PhysicalEducationTeacher extends Teacher{
//    @Override
//    public int compare(Student st1, Student st2){
//        return st1.height - st2.height;
//    }
//}





