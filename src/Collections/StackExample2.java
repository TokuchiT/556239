package Collections;
import java.util.Stack;
/*
Methods

push - добавляет элемент в самый верх стэка
peek - возвращает элемент с самого верха стэка,
но не удаляет его
pop - возвращает элемент который находится на самом верху стэка
его удаляет. Элемент как бы выходит
isEmpty - проверяет пуст ли stack
 */
public class StackExample2 {
    public static void main(String[] args) {
        Stack<String> list = new Stack<>();
        list.push("Zaur");
        list.push("Misha");
        list.push("Oleg");
        list.push("Katya");
        System.out.println(list);
         System.out.println(list.peek());

        while(!list.isEmpty()) {
            System.out.println(list.pop());
        }
        System.out.println(list);

//        System.out.println(list.pop());
//        System.out.println(list);
//        System.out.println(list.pop());
//        System.out.println(list.pop());
//        System.out.println(list.pop());
        // System.out.println(list.pop()); EmptyStackException
    }
}
