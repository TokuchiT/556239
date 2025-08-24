package ComparableAndComparator;

import java.util.Comparator;

public class Zadanie2 {
}



class D implements Comparable<Student>, Comparator<Student> {
    @Override
    public int compareTo(Student st){
        return st.grade - st.grade;
    }

    @Override
    public int compare(Student st1, Student st2) {
        return st1.name.compareTo(st2.name);
    }
}
