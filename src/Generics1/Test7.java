package Generics1;

import java.util.ArrayList;
import java.util.List;

/*
Wild card(сильная карта) - <?>
При использовании wild card мы не можем использовать методы которые меняют объект
wild cards можно разграничивать, например <? extends Number>
 */
public class Test7 {
    public static void main(String[] args) {
        //List<Number> l = new ArrayList<Integer>();
        //ArrayList<Integer> не является сабом для List<Number> l
        List<?> list = new ArrayList<Integer>();
        //List<?> является супертипом для ArrayList<Integer> и для любого ArrayList

        List <Double> list1 = new ArrayList<>();
        list1.add(3.14);
        list1.add(3.14);
        list1.add(3.14);

        showListInfo(list1);

        List<?> list2 = new ArrayList<>();

        //list2.add("String");
        /*
        Когда мы работаем с <?> мы как бы говорим компилятору
        что на месте ? может быть что угодно ? тоже самое, что неизвестный тип
        компилятор видит что мы пытаемся передать String  переменную а тип переменной не видит
        то есть он отказывается добавлять Стринг в Лист тип которого он не знает
         */

        List<? extends Number> list3 = new ArrayList<>();
        //list3.add(23); нельзя

        //метод который находит сумму всех элементов ArrayList
    }

    public double sum(List<? extends Number> s) {
        double res = 0;
        for(Number n: s) {
            res += n.doubleValue();
        }
        return res;
    }
    /*
Хотим написать метод, который будет выводить на экран абсолютно любой лист

 */
    static public void showListInfo(List<?> list) {
        System.out.println(list);

    }
    /*
    Но почему бы так не написать?
    static public void showListInfo(List<Object> list) {
        System.out.println(list);
        Потому что мы не сможем поставить в параметр например Stringовый лист
        так как он неявляется подтипом List<Object> list
    }
    */
}

/*
Хотим написать метод, который будет выводить на экран абсолютно любой лист

 */

class AA <X extends List<?>> {

}
