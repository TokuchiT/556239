package Collections;
import java.util.ArrayList;
import java.util.List;
/*
ArrayList - часто используемый класс
Представляет собой динамический массив(массив, который может изменять длину)
Данную коллекцию нужно использовать тогда когда нам нужен массив, в который
можно добавить элемент и из которого элемент можно удалить.

В основе ArrayList лежит массив типа Object и первоначальный capacity этого
equals перезаписан
массива - 10 элементов
 */

public class ArrayListPr {
    public static void main(String[] args) {
        ArrayList aL1 = new ArrayList();
        aL1.add("String");
        ArrayList aL2 = new ArrayList(30);
        ArrayList aL3 = new ArrayList(aL1);
        ArrayList<String> aL4 = new ArrayList<>();
        List<String> aL5 = new ArrayList<>();
        List<String> aL6 = new ArrayList<String>();
        aL5.add("awd");
        System.out.println(aL1.equals(aL3));
        System.out.println(aL1==aL3);

        StringBuilder sB1 = new StringBuilder("WWW");
        StringBuilder sB2 = new StringBuilder("WWW");

        ArrayList arr1 = new ArrayList();
        arr1.add(sB1);
        ArrayList arr2 = new ArrayList(arr1);
        System.out.println(arr1.equals(arr2));//true
        System.out.println(arr1 == arr2);//false
        System.out.println(arr1.get(0) == arr1.get(0));//true



    }
}
/*
Следует учесть что для создания и заполнения нового массива в основе ArrayList
требуется определенное время, поэтому если мы заранее знаем, что в ArrayList будет
хранится более 10 элементов лучше сразу указать capacity массива
 */