package ComparAndGenericsPovtor.Zadanie;
import java.util.ArrayList;
import java.util.List;
public class Test {
}

class A{
    public static void main(String[] args) {
        List <?> list = new ArrayList<String>();
    }
}

class B extends A{}

class C extends A{}

class Gen<T> {
    T obj;

    Gen(T o){
        obj = o;
    }

    public void vhod(Gen<? extends A> a) {

    }

    public void vhod1(Gen<? super B> a) {

    }
}
