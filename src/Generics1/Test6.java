package Generics1;
/*
Type erasure(Стирание типов)

ArrayList<Integer> aL1 = new ArrayList<>();
int i = aL1.get(0);
Информацию о дженериках знает только компилятор
Java же видит данный код так:
ArrayList aL1 = new ArrayList();
int i = (Integer)aL1.het(0);

Данный процесс называется стирание типов, когда
Java не видит <Integer>. Было сделано для обратной
совместимости



 */
public class Test6 {
//    public void abc(Info2 <String> s) {
//        String res = s.getValue();
//    }
//
//    public void abc(Info2 <Integer> s1) {
//        Integer res = s1.getValue();
//    }
    //Данные методы для JVM имеют одинаковую сигнатуру:
    //public void abc(Info2 s); так как информация про
    //джнерики стирается


}

class Info2 <T> {
    private T t;
    public Info2(T t) {
        this.t = t;
    }

    public T getValue() {
        return t;
    }

    public String toString() {
        return "[" +  t + "]";
    }
}

class Parent {
        public void abc(Info2 <Integer> s1) {
            Integer res = s1.getValue();
        }
}

class Child extends Parent {
//    @Override
//    public void abc(Info2 <String> s1) {
//        String res = s1.getValue();
//    }
    //Так нельзя делать так как компилятор знает что
    //при кастинге сабкласса выйдут ошибки
    //Parent t1 = new Child();
    //
}
