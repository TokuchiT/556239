/*
Для JVM не существует понятия Дженериков, для JVM
информация о дженериках стирается, вместо Т подставляется Object

Если например T extends Number то компилятор использует вместо Object
Number
 */

package Generics1;

import java.util.ArrayList;
import java.util.List;

//subtyping в Generics
public class Test5 {
    public static void main(String[] args) {
        //X x = new Y();
//        //List<X> list1 = new ArrayList<Y>();
//        //так нельзя писать так как ArrayList<Y> не является подтипом List<X>
//        List<X> list2 = new List<Y>();

        /*
        !!!ПУСКАЙ МОЖНО БЫЛО БЫ ПИСАТЬ ТАК
        List<Number> list = new ArrayList<Integer>();
        !!!ТОГДА
        list.add(1000000000000000000L);
        list.add(3.12);
        Но в таком случае получается, что мы добавляем в ArrayList с параметром Integer
        Double значения, а так нельзя


        */

    }
}


class X{
    public <T extends Number> T getNumber(T t) {
        return t;
    }
}

class Info1 <Y extends X & I1 & I2>{}


interface I1{}
interface I2{}