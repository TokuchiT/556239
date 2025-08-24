package ComparAndGenericsPovtor;

import java.util.ArrayList;
import java.util.List;

public class Test3 {
    public static void main(String[] args) {
        Integer[] arrInt = {1,5,3};
        String[] StringArr = {"w", "wd", "wc"};
//        rerurnFirstElementInt r1 = new rerurnFirstElementInt(arrInt);
//        System.out.println(r1.returnInt());
//
//        rerurnFirstElementString r2 = new rerurnFirstElementString(StringArr);
//        System.out.println(r2.returnString());

//        returnFirstElement<Integer> s1 = new returnFirstElement<Integer>(arrInt);
//        System.out.println(s1.FirstElement());
//
//        returnFirstElement<String> s2 = new returnFirstElement<String>(StringArr);
//        System.out.println(s2.FirstElement());

        A a = new A();
        //a.returnElemet(arrInt);

        List<String> list = new ArrayList<>();
        //List list = new ArrayList();
        list.add("dddawd");
        //list.add((Object)awd);

        System.out.println(a.returnElemet(arrInt));

    }
}

//Параметризованные классы!!!
class A{
    public <T> T returnElemet(T[] arr) {
        T t = arr[0];
        return t;
    }

    public Integer returnElemet(Integer[] arr) {
        int t = arr[0];
        System.out.println("wadawdawddddawdawdawda");
        return t;
    }
    /*
    Integer наследует Object а вместо T в первом методе подставляется Object, поэтому будет выбираться наиболее подходящий метод
     */

//    public void abc(List<String> a) {
//        System.out.println("abc1");
//    }
//
//    public void abc(List<Integer> a) {
//        System.out.println("abc2");
//    }

    //для JVM эти два метода выглядят так

    //    public void abc(List a) {
//        System.out.println("abc1");
//    }
//
//    public void abc(List a) {
//        System.out.println("abc2");
//    }
    //У них одинаковвя сигнатура и какой метод вызывать непонятно
}

class returnFirstElement <T extends A> {
    T[] arr;

    returnFirstElement(T[] arr) {
        this.arr = arr;
    }

    T FirstElement() {
      return arr[0];
    }
}

//class rerurnFirstElementInt {
//    int[] arr;
//    rerurnFirstElementInt(int[] arr) {
//        this.arr = arr;
//    }
//
//    public int returnInt() {
//        return arr[0];
//    }
//}
//
//class rerurnFirstElementString {
//    String[] arr;
//    rerurnFirstElementString(String[] arr) {
//        this.arr = arr;
//    }
//
//    public String returnString() {
//        return arr[0];
//    }
//}

class A1 {
    A1() throws Exception{
            throw new Exception("awd");
    }
}

class A2 extends A1{
    A2() throws Exception{
        super();
    }
}


class C{
    void returnElemet(List<String> arr) {
        System.out.println("awd");
    }
}

class D extends C{
    @Override
    public void returnElemet(List<String> arr) {
        System.out.println("wadawd");
    }

    /*
    public void returnElemet(List<Integer> arr) {
        System.out.println("kjlk");
    }
    returnElemet из С унаследовался в D
    returnElemet из D - это перезаписаный метод для returnElement из С
    а значит они не overriding и java не знает какой метод вызвать из - за стирания методов, они overloaded

    К Overiding параметризированных методов нужно относится очень внимательно
     */
}
















