/*
Параметризированные классы
class Info <T>{
    private T value;
    public Info(T value) {
        this.value = value;
    }
    @Override
    public String toString() {
        return "[" + value + "]";
    }
}

<T> - это какой - то любой тип
на его место можно поставить какой угодно тип данных
и внутри тела класса вместо Т будет использован тип который мы указали

Чем хорош такой класс?
Если бы нам нужно было написать подобный класс Info для String, StringBuilder,
Human, нам бы пришлось писать три разных класса, типа

class infoHuman {
    private Human h;
    public infoHiman(Human h) {
        this.h = h;
    }
    public String toString() {
        return "[" + h + "]";
    }
}

T - временно исполняет роль типа данных
 */

package Generics1;

public class Test2 {
    public static void main(String[] args) {
        Info <String> st = new Info<>("ThisIsString");
        System.out.println(st);
        String s = st.getValue();
    }
}

//нужно создать класс, в котором будет содержаться одно значение
//но нам пока не известно какого типа это значение, т.к оно может быть
//любым. И мы хоти выводить это значение в красивом виде

class Info <T>{
    private T value;//данная переменная не может быть static
    /*
    так как если бы она была static, то при использовании Info с
    String, StringBuilder, Animal, value была бы одной для всех объектов
    этих разных типов данных, а какого бы типа данных она была?
     */
    public Info(T value) {
        this.value = value;
    }
    @Override
    public String toString() {
        return "[" + value + "]";
    }

    public T getValue() {
        return value;
    }
}

