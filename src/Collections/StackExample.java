package Collections;
/*
Stack - наследник vector
Stack - устаревший syncronized класс.
Использует принцип LIFO(Последний вошел первый вышел)

Можно сравнить со стопкой тарелок, последняя тарелка которую положили
на самый верх будет взята первой
Не рекомендован для импользования

В Java методы, которые вызывают другие методы
выполняются в стеке
 */
public class StackExample {

    static void abc1() {
        System.out.println("abc1 starts");//3
        System.out.println("abc1 ends");//4
    }

    static void abc2() {
        System.out.println("abc2 starts");//2
        abc1();
        System.out.println("abc2 ends");//5
    }

    static void abc3() {
        System.out.println("abc3 starts"); //1
        abc2();
        System.out.println("abc3 ends");//6
    }

    public static void main(String[] args) {
        System.out.println("Main starts");//0
        abc3();
        System.out.println("Main ends");//7
    }

}
