package ComparAndGenericsPovtor;

import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

//<?> ? вопроса - любой класс, подставляемый в Т
//на самом деле ? подставляется в Т когда в него еще ничего не подставлено
public class Test4 {
}

class A12 <T> {
//    public void abc(<?> t) { так нельзя так как в T в данном случае уже что-то подставлено
//        System.out.println(t);
//    }
}

class W {
    public static void main(String[] args) {
        List<?> list = new ArrayList<>();
        //list.add("awd");
        //list.add(23);
        /*
        Так нельзя так как Java не знает какого типа list!
         */
    }
}

class A13 {
    //public void abc(List<T> t) {} так тоже не получиться написать
    /*
    Сам List<Т> выглядит так
    а мы же не можем Т запихнуть в Т, только если у нас нет класса Т
     */
    public void abc(List<?> t) {}
}
