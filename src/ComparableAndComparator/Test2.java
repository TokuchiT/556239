package ComparableAndComparator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

//Comparable(способный быть сравниваемым)
//Используется для сравнения объектов используя естественный порядок
//при его имплементации нужно перезаписать метод compareTo
//Comparator отличается от Comarable только кол-вом параметров

/*
И так перед нами стоит задача сортировки объектов внутри листов, массивов.
Отсортировать данные в листе можно с помощью метода sort класса Collections и данный
метод спокойно сортирует существующие в Java классы, однако с пользовательскими данными
работать не умеет, т.к не понимает по каким критерием сравнивать объекты.
Для того чтобы дать понять sort как наши данные сравнивать, нужно самим прописать критерии
сравнения, делается это с помощью двух методов compare(Comparator) и compareTo(Comparable)

compare(Comparator) можно использовать в классе A, если он был имплементирован в классе B
по объекту типа класса B. Или можно имплементировать в класс A и использовать по объекту A

compareTo(Comparable) можно использовать в классе A имплементировав в класс A. Только так

Можно одновременно пользоваться и тем и другим интерфейсом

Когда необходим Comparater?
String имплементирует Comparable, который реализует над строками естественную сортировку.
а если мы захоти чтобы сортировка была от Z до A мы же не можем переписапть Comparable
но мы сможем написапть comparator для этой цели

Чтобы не создавать класс под comparator можно использовать лямбда выражения

Comparator - интерфейс который сравнивает объекты используя неестественный порядок

Желательно чтобы при сравнении в интерфейсе то что == 0, то должно быть и в equals равно




 */
public class Test2{



    public static void main(String[] args) {

        List <Employee> list = new ArrayList<>();
        Employee emp1 = new Employee(100, "Zaur", "Tregulov", 12345);
        Employee emp2 = new Employee(15, "Ivan", "Petrov", 6542);
        Employee emp3 = new Employee(123, "Ivan", "Sidorov", 8542);

        list.add(emp1);
        list.add(emp2);
        list.add(emp3);

        Collections.sort(list, new Employee(100, "Zaur", "Tregulov", 12345));
        System.out.print(list);

        //Collections.sort(list);
        //Java будет ругаться так как не знает как делать сортировку наших объектов
        //Java не знает критериев для сортировки, данные критерии мы должны задать сами

        //И мы решили сравнивать employee по ID
        //Collections.sort(list, new IdComparator());
        System.out.println(list);

        //Employee[] arrEmp = new Employee[]{emp1, emp2, emp3};
        //Arrays.sort(arrEmp);
        /*
        Если у нас не имплементирован Comparable, то при попытке отсортировать массив
        компилятор не выдаст ошибки, но будет выброшена ошибка при Runtime
        в случае с List ошибку выдаст компилятор
         */

    }
}


class Employee implements Comparator<Employee>{

    @Override
    public int compare(Employee emp1, Employee emp2) {
        return emp1.id - emp2.id;
    }

        //implements Comparable<Employee> {
    int id;
    String name;
    String surname;
    int sallary;

    public Employee(int id, String name, String surname, int sallary) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.sallary = sallary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", sallary=" + sallary +
                '}';
    }

//    @Override
//    public int compareTo(Employee AnotherEmp) {
////        if(this.id == AnotherEmp.id){
////            return 0;
////        }
////        else if(this.id < AnotherEmp.id) {
////            return -1;
////        }
////        else {
////            return 1;
////        }
//
//        //return this.id - Another.id так тоже можно(одной строкой) в основном все пишут так
//        int res = this.name.compareTo(AnotherEmp.name);
//        if(res == 0) {
//            res = this.surname.compareTo(AnotherEmp.surname);
//        }
//        return res;
//    }
    /*
    Если текущий объект больше объекта в параметре, то return + число
                        меньше объекта в параметре, то return - число
                        равно объекту в параметре, то return 0
     */
}


//class IdComparator implements Comparator<Employee> {
//    @Override
//    public int compare(Employee emp1, Employee emp2){
//        return emp1.id - emp2.id;
//    }
//}

//class IdComparable implements Comparable<Employee> {
//    @Override
//    public int compareTo(Employee emp1){
//        return this.id - emp1.id;
//    }
//}




















