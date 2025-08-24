/*
Параметризированные методы - методы в параметре которого есть дженерики
Полезно использовать для методов, которые будут использоваться для широкого
круга типов данных

<T> T - так компилятор понимает что мы пользуемся дженериками

 */

package Generics1;

import java.util.ArrayList;

public class Test4 {
    public static void main(String[] args) {
        ArrayList<Integer> aL = new ArrayList<>();
        aL.add(23);
        aL.add(1199);
        aL.add(123);
        int result = GetMethod.getSecondElemet(aL);
        System.out.println(result);

        ArrayList<String> aL1 = new ArrayList<>();
        aL1.add("Arr");
        aL1.add("List");
        aL1.add("Massiv");
        String  resultS = GetMethod.getSecondElemet(aL1);
        System.out.println(resultS);
    }
}

class GetMethod {
    public static <T> T getSecondElemet(ArrayList<T> aL) {
        return aL.get(1);
    }
}


