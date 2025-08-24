package Generics1;

public class Test3 {
    public static void main(String[] args) {
        Pair<String, Integer> st = new Pair<>("Privet", 23);
        //st.value1 = "";
    }
}

class Pair<V1, V2> {
    private V1 value1;
    private V2 value2;

    public V1 abc() {
        return value1;
    }

    public Pair(V1 value1, V2 value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public V1 getFirstValue() {
        return value1;
    }

    public V2 getSecondValue() {
        return value2;
    }
}


class OtherPair<T> {
    private T value1;
    private T value2;

    public OtherPair(T value1, T value2) {
        this.value1 = value1;
        this.value2 = value2;
    }


}
